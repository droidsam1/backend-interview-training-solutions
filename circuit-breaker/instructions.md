
# Circuit Breaker

**Timebox:** 60 minutes.

## Candidate brief

Build a breaker with `CLOSED`, `OPEN` and `HALF_OPEN` behavior.

- In `CLOSED`, failures in `(now - window, now]` trigger opening at threshold.
- `OPEN` rejects until cooldown expires, then exactly one probe may enter `HALF_OPEN`.
- Probe success closes and clears failures.
- Probe failure reopens.
- Ordinary successes in `CLOSED` do not clear failures.

Start with sequential calls.

## Deliverables

- Working implementation.
- At least three additional tests.
- A short complexity analysis.
- A verbal explanation of trade-offs.

Clarify unspecified inputs before coding.

---

**Language:** Java 21.

**You may ask me clarification questions in English. I'll act as your interviewer.**