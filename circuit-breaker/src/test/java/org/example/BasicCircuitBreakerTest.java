package org.example;


import org.example.CircuitBreaker.CircuitBreakerStateEnum;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

import static org.example.CircuitBreaker.CircuitBreakerStateEnum.*;
import static org.junit.jupiter.api.Assertions.*;

class BasicCircuitBreakerTest {

    private final Duration cooldown = Duration.of(2, ChronoUnit.SECONDS);

    private Instant fixedInstant = Instant.now();
    private final Clock clock = new Clock() {
        @Override
        public ZoneId getZone() {
            return ZoneId.systemDefault();
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return null;
        }

        @Override
        public Instant instant() {
            return fixedInstant;
        }
    };

    @Test
    void inClosedStateOrdinarySuccessDoesNotClearFailures() {
        var circuitBreaker = buildBasicCircuitBreaker();

        assertEquals(0, circuitBreaker.getErrorsWithinSlidingWindow());

        circuitBreaker.recordFailure();
        circuitBreaker.recordSuccess();
        assertEquals(1, circuitBreaker.getErrorsWithinSlidingWindow());

        circuitBreaker.recordFailure();
        circuitBreaker.recordSuccess();
        assertEquals(2, circuitBreaker.getErrorsWithinSlidingWindow());
    }


    @Test
    void openRejectsUntilCooldownExpires() {
        var threshold = 3;
        var circuitBreaker = buildBasicCircuitBreakerIn(threshold, OPEN, threshold);
        circuitBreaker.recordFailure();
        assertTrue(circuitBreaker.getErrorsWithinSlidingWindow() >= threshold);
        assertFalse(circuitBreaker.allowRequest());
        assertEquals(OPEN, circuitBreaker.state());

        advanceClock(cooldown.plus(1, ChronoUnit.SECONDS));
        assertTrue(circuitBreaker.allowRequest());
        assertEquals(HALF_OPEN, circuitBreaker.state());
    }

    private void advanceClock(Duration duration) {
        this.fixedInstant = this.fixedInstant.plus(duration);
    }

    private BasicCircuitBreaker buildBasicCircuitBreaker() {
        int threshold = 3;
        return buildBasicCircuitBreaker(threshold, CLOSED, 0);
    }

    private BasicCircuitBreaker buildBasicCircuitBreakerIn(int threshold, CircuitBreakerStateEnum state, int currentErrors) {
        return buildBasicCircuitBreaker(threshold, state, currentErrors);
    }

    private BasicCircuitBreaker buildBasicCircuitBreaker(int threshold, CircuitBreakerStateEnum state, int currentErrors) {
        Duration window = Duration.of(3, ChronoUnit.SECONDS);
        return new BasicCircuitBreaker(clock, window, threshold, cooldown, currentErrors, state);
    }

}