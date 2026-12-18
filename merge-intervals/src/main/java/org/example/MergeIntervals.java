package org.example;

import java.util.ArrayList;
import java.util.List;

public class MergeIntervals {

    public List<ClosedInterval> merge(List<ClosedInterval> input) {
        final List<ClosedInterval> sortedInput = input.stream().sorted(ClosedInterval::compare).toList();

        if (sortedInput.size() < 2) {
            return sortedInput;
        }

        return mergeOverlapping(sortedInput);
    }

    private List<ClosedInterval> mergeOverlapping(List<ClosedInterval> sortedInput) {
        var mergedIntervals = new ArrayList<ClosedInterval>();

        var workingInterval = sortedInput.getFirst();
        for (int i = 0; i < sortedInput.size() - 1; i += 1) {
            var nextInterval = sortedInput.get(i + 1);

            if (workingInterval.end() >= nextInterval.start()) {
                workingInterval = new ClosedInterval(workingInterval.start(), Math.max(nextInterval.end(), workingInterval.end()));

            } else {
                mergedIntervals.add(workingInterval);
                workingInterval = nextInterval;
            }
        }
        mergedIntervals.add(workingInterval);

        return mergedIntervals;
    }

}
