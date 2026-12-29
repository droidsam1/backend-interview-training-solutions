q. Before I start, I'd like to clarify a couple of things, all network failures are failures? what I should set as initial threeshold?

r. ----
1. Network failures: Yes. Assume the caller is responsible for classifying the outcome of each request and reporting it through recordFailure() or recordSuccess().
2. Failure threshold: It should be configurable through the constructor. You can assume it is a positive integer. No default value is required.
   Any other questions before you start?

q. about recordFailure() or recordSuccess(), those are part of the public interface of the circuit breaker, right? you have not mentioned before

r.------

Yes, that's correct. I should have mentioned the public interface in the initial brief.
```
public CircuitBreaker(Clock clock, Duration window, int threshold, Duration cooldown)

public boolean allowRequest()

public void recordFailure()

public void recordSuccess()
```

The caller is responsible for requesting permission before executing a request and reporting its outcome afterwards.