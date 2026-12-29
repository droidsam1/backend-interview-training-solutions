package org.example;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static org.example.CircuitBreaker.CircuitBreakerStateEnum.*;

public class BasicCircuitBreaker implements CircuitBreaker {

    private final Clock clock;
    private final Duration window;
    private final int threshold;
    private final Duration cooldown;
    private CircuitBreakerStateEnum state;
    private int errors;
    private final Lock lock = new ReentrantLock();
    private Instant lastSawError;

    public BasicCircuitBreaker(Clock clock, Duration window, int threshold, Duration cooldown) {
        this.clock = clock;
        this.window = window;
        this.threshold = threshold;
        this.cooldown = cooldown;
        this.state = CLOSED;
        this.errors = 0;
    }

    protected BasicCircuitBreaker(Clock clock, Duration window, int threshold, Duration cooldown, int errors, CircuitBreakerStateEnum state) {
        this.clock = clock;
        this.window = window;
        this.threshold = threshold;
        this.cooldown = cooldown;
        this.errors = errors;
        this.state = state;
    }

    @Override
    public boolean allowRequest() {
        try {
            lock.lock();
            if (lastSawError != null) {
                var allowProbe = clock.instant().isAfter(lastSawError.plus(cooldown));
                if (allowProbe) {
                    state = CircuitBreakerStateEnum.HALF_OPEN;
                }
                return allowProbe;
            }
            return state.equals(CLOSED);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void recordFailure() {
        try {
            lock.lock();
            lastSawError = clock.instant();
            errors++;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void recordSuccess() {
        try {
            lock.lock();
            if (state.equals(HALF_OPEN)) {
                this.state = OPEN;
            }
        } finally {
            lock.unlock();
        }
    }

    int getErrorsWithinSlidingWindow() {
        try {
            lock.lock();
            //I missed to count only errors withing the window, error shouldnt'be a single int
            return errors;
        } finally {
            lock.unlock();
        }
    }

    CircuitBreakerStateEnum state() {
        return state;
    }
}
