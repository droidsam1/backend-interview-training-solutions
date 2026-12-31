package org.example;

public interface CircuitBreaker {

    boolean allowRequest();

    void recordFailure();

    void recordSuccess();

    enum State {
        CLOSED, OPEN, HALF_OPEN
    }


}


