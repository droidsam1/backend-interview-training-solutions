package org.example;

import java.util.ArrayList;
import java.util.List;

public class MergeIntervals {

    public List<ClosedInterval> merge(List<ClosedInterval> input) {
        // Time Complexity: O(N log N) sorting + O(N) merging -> O(N log N)
        // Additional Space: N for the sorted copy + K intervals for the output -> N
        final List<ClosedInterval> sortedInput = input.stream().sorted(ClosedInterval::compare).toList();

        if (sortedInput.size() < 2) {
            return sortedInput;
        }

        return mergeOverlapping(sortedInput);
    }

    private List<ClosedInterval> mergeOverlapping(List<ClosedInterval> sortedInput) {
        List<ClosedInterval> results = new ArrayList<>();


        var workingInterval = sortedInput.getFirst();
        for (int i = 1; i < sortedInput.size(); i++) {
            var currentInterval = sortedInput.get(i);
            if (workingInterval.end() >= currentInterval.start()) {
                workingInterval = new ClosedInterval(workingInterval.start(), Math.max(workingInterval.end(), currentInterval.end()));
            } else {
                results.add(workingInterval);
                workingInterval = currentInterval;
            }
        }
        results.add(workingInterval);

        return results;
    }


}
