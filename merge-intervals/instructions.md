# MergeIntervals

**Timebox:** 30 min. **Run:** `bash run.sh merge-intervals` / `./run.ps1 merge-intervals`.

## Candidate brief
Implement a function that receives a list of closed intervals and merges intervals that overlap or share an endpoint. Return their union as a list of nonoverlapping intervals in ascending order by start.

A closed interval `[start, end]` includes both endpoints. For example, `[1, 3]` and `[3, 5]` share the endpoint 3 and must merge into `[1, 5]`. In contrast, `[1, 2]` and `[3, 4]` remain separate: integer adjacency alone does not count as touching.

## Contract

- The input list may be unsorted and may contain duplicates or nested intervals.
- Assume the list and its elements are non-null, and every interval is valid (`start <= end`). These null assumptions are explicit training clarifications.
- Endpoints are Java `int` values; negative values and zero-length intervals such as `[2, 2]` are allowed.
- Empty input returns an empty list.
- The output must cover exactly the same points as the input, in ascending order, with no overlapping or touching intervals remaining.
- Do not mutate the input list or its intervals. In particular, preserve the original list order.
- No concurrency, I/O, framework or additional infrastructure is required.

## Examples

| Input | Expected output | Explanation |
|---|---|---|
| `[[1,4], [3,6]]` | `[[1,6]]` | Overlapping intervals. |
| `[[1,3], [3,5]]` | `[[1,5]]` | Shared endpoint. |
| `[[1,2], [3,4]]` | `[[1,2], [3,4]]` | Separate intervals. |
| `[[8,9], [3,5], [1,3]]` | `[[1,5], [8,9]]` | Unsorted input and shared endpoint. |
| `[[1,10], [2,3], [1,10]]` | `[[1,10]]` | Nested and duplicate intervals. |
| `[[-3,0], [0,2]]` | `[[-3,2]]` | Negative endpoints. |
| `[[2,2]]` | `[[2,2]]` | A single point is a valid interval. |
| `[]` | `[]` | Empty input. |

The bracket notation above represents `Interval` objects, not a required text input/output format.
## Deliverables
Working implementation, at least three additional tests, a short complexity analysis and a verbal explanation of trade-offs. Clarify unspecified inputs before coding. Do not read interviewer notes before your first attempt.

Starter: `src/main/java/training/MergeIntervals.java`. The provided tests are deliberately incomplete.
