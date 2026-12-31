package org.example;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CircuitBreakerTest {

    //I realized at 10:06 that I need to set a fixed instant after a few debug tries, while debugging failuresTriggerOpeningAtThreshold :(
    private Instant fixedInstant = Instant.now();
    private final Clock aFakeClock = new Clock() {
        @Override
        public ZoneId getZone() {
            return null;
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
    private final Duration slidingTimeWindow = Duration.of(10, ChronoUnit.SECONDS);
    private final int errorThreshold = 3;
    private final Duration coolDown = Duration.of(3, ChronoUnit.SECONDS);

    @Test
    void aCircuitBreakerIsClosedByDefault() {
        var aBreaker = new BasicCircuitBreaker(aFakeClock, slidingTimeWindow, errorThreshold, coolDown);

        assertTrue(aBreaker.allowRequest());
    }


    @Test
    void failuresTriggerOpeningAtThreshold() {
        var aBreaker = new BasicCircuitBreaker(aFakeClock, slidingTimeWindow, errorThreshold, coolDown);
        assertTrue(aBreaker.allowRequest());

        aBreaker.recordFailure();
        aBreaker.recordFailure();
        assertTrue(aBreaker.allowRequest());
        aBreaker.recordFailure();
        //at errorThreshold the circuit gets open
        assertFalse(aBreaker.allowRequest());
    }

    @Test
    void openRejectsUntilCooldownExpires() {
        var aBreaker = new BasicCircuitBreaker(aFakeClock, slidingTimeWindow, errorThreshold, coolDown);
        assertTrue(aBreaker.allowRequest());

        aBreaker.recordFailure();
        aBreaker.recordFailure();
        assertTrue(aBreaker.allowRequest());
        aBreaker.recordFailure();
        //at errorThreshold the circuit gets open
        assertFalse(aBreaker.allowRequest());

        fixedInstant = fixedInstant.plus(coolDown);
        assertTrue(aBreaker.allowRequest());
    }

    @Test
    void probeSuccessClosesAndClearFailures() {
        var aBreaker = new BasicCircuitBreaker(aFakeClock, slidingTimeWindow, errorThreshold, coolDown);
        assertTrue(aBreaker.allowRequest());

        aBreaker.recordFailure();
        aBreaker.recordFailure();
        assertTrue(aBreaker.allowRequest());
        aBreaker.recordFailure();
        //at errorThreshold the circuit gets open
        assertFalse(aBreaker.allowRequest());

        fixedInstant = fixedInstant.plus(coolDown);
        assertTrue(aBreaker.allowRequest());

        aBreaker.recordSuccess();
        assertTrue(aBreaker.allowRequest());
        aBreaker.recordFailure();
        assertTrue(aBreaker.allowRequest());
    }


}
