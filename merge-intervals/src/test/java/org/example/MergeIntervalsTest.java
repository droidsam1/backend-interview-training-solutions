package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


class MergeIntervalsTest {

    public MergeIntervals mergeIntervals = new MergeIntervals();

    @Test
    void inputListCanContainUnsortedIntervals() {
        var input = List.of(ClosedInterval.of(2, 3), ClosedInterval.of(0, 1));
        var output = mergeIntervals.merge(input);

        assertTrue(output.containsAll(List.of(ClosedInterval.of(2, 3), ClosedInterval.of(0, 1))));
    }

    @Test
    void inputListCanContainDuplicates() {
        var input = List.of(ClosedInterval.of(1, 3), ClosedInterval.of(1, 3));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(1, 3)), output);
    }

    @Test
    void emptyInputReturnsEmptyList() {
        var input = new ArrayList<ClosedInterval>();
        var output = mergeIntervals.merge(input);
        assertTrue(output.isEmpty());
    }

    @Test
    void mergeIntervalsDoesNotMutateTheInput() {
        var mutableInput = new ArrayList<>(List.of(ClosedInterval.of(1, 3), ClosedInterval.of(0, 1)));
        var copy = List.of(ClosedInterval.of(1, 3), ClosedInterval.of(0, 1));
        mergeIntervals.merge(mutableInput);

        assertEquals(copy, mutableInput);
    }

    @Test
    void mergeIntervalsMustSortIntervalsThatDoNotOverlap() {
        var input = List.of(ClosedInterval.of(2, 3), ClosedInterval.of(0, 1));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(0, 1), ClosedInterval.of(2, 3)), output);
    }

    @Test
    void mergeIntervalsKeepsSeparateIntervals() {
        var input = List.of(ClosedInterval.of(1, 2), ClosedInterval.of(3, 4));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(1, 2), ClosedInterval.of(3, 4)), output);
    }

    @Test
    void mergeIntervalsOverlappingIntervals() {
        var input = List.of(ClosedInterval.of(1, 4), ClosedInterval.of(3, 6));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(1, 6)), output);
    }

    @Test
    void mergeIntervalsUnsortedAndShareEndpoint() {
        var input = List.of(ClosedInterval.of(8, 9), ClosedInterval.of(3, 5), ClosedInterval.of(1, 3));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(1, 5), ClosedInterval.of(8, 9)), output);
    }

    @Test
    void aSinglePointIsValidInterval() {
        var input = List.of(ClosedInterval.of(2, 2));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(2, 2)), output);
    }

    @Test
    void supportsNegativeEndpoints() {
        var input = List.of(ClosedInterval.of(-3, 0), ClosedInterval.of(0, 2));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(-3, 2)), output);
    }

    @Test
    void mergeIntervalsUnsortedAndMultipleShareEndpoint() {
        //[[1,4], [3,6], [5,8], [12,14]]
        var input = List.of(ClosedInterval.of(12, 14), ClosedInterval.of(1, 4), ClosedInterval.of(3, 6), ClosedInterval.of(5, 8), ClosedInterval.of(14, 18));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(1, 8), ClosedInterval.of(12, 18)), output);
    }


}