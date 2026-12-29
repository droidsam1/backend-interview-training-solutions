package org.example;

public interface CircuitBreaker {

    boolean allowRequest();

    void recordFailure();

    void recordSuccess();

    enum CircuitBreakerStateEnum {
        OPEN, CLOSED, HALF_OPEN
    }
}


