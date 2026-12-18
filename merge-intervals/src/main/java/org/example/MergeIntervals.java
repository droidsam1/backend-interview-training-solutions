package org.example;

import java.util.ArrayList;
import java.util.List;

public class MergeIntervals {

    public List<ClosedInterval> merge(List<ClosedInterval> input) {
        List<ClosedInterval> sortedInput = input.stream().sorted(ClosedInterval::compare).toList();

        return mergeOverlapping(sortedInput);
    }

    private List<ClosedInterval> mergeOverlapping(List<ClosedInterval> sortedInput) {

        var mergedIntervals = new ArrayList<ClosedInterval>();

        for (int i = 0; i < sortedInput.size() - 1; i += 2) {
            var o1 = sortedInput.get(0);
            var o2 = sortedInput.get(1);

            if (o1.end() > o2.start()) {
                var joined = new ClosedInterval(o1.start(), o2.end());
                mergedIntervals.add(joined);

            } else {
                mergedIntervals.add(o1);
                mergedIntervals.add(o2);
            }

        }

        return mergedIntervals;
    }

}
