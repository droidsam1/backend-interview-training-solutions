q. is there any interface defined or should we defined ourselves?

answer: Yes, the public API is already defined. Please use the following signatures:

```
public CircuitBreaker(Clock clock, Duration window,
int threshold, Duration cooldown)

public boolean allowRequest();

public void recordFailure();

public void recordSuccess();
```

The internal implementation is entirely up to you.

Any other clarification questions?