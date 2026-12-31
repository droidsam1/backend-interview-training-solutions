package org.example;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Queue;

public class BasicCircuitBreaker implements CircuitBreaker {
    private final Clock clock;
    private final Duration window;
    private final int errorThreshold;
    private final Duration cooldown;
    private State state;
    private final Queue<Instant> errorsInTheWindow;

    public BasicCircuitBreaker(Clock clock, Duration window, int errorThreshold, Duration cooldown) {
        this.clock = clock;
        this.window = window;
        this.errorThreshold = errorThreshold;
        this.cooldown = cooldown;
        this.state = State.CLOSED;
        this.errorsInTheWindow = new ArrayDeque<>();
    }

    @Override
    public boolean allowRequest() {
        if (!errorsInTheWindow.isEmpty()) {
            Instant lastError = errorsInTheWindow.stream().toList().getLast();

            if (state.equals(State.OPEN) && (lastError != null && clock.instant().compareTo(lastError.plus(cooldown)) >= 0)) {
                state = State.HALF_OPEN;
                return true;
            }
        }

        return state.equals(State.CLOSED);
    }

    @Override
    public void recordFailure() {
        errorsInTheWindow.offer(clock.instant());
        while (errorsInTheWindow.peek().compareTo(clock.instant().minus(window)) <= 0) {
            errorsInTheWindow.poll();
        }

        if (errorsInTheWindow.size() >= errorThreshold) {
            state = State.OPEN;
        }
    }

    @Override
    public void recordSuccess() {
        if (state.equals(State.HALF_OPEN)) {
            this.state = State.CLOSED;
            this.errorsInTheWindow.clear();
        }

    }
}
