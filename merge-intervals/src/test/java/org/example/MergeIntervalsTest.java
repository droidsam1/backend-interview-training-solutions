package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class MergeIntervalsTest {

    public MergeIntervals mergeIntervals = new MergeIntervals();

    @Test
    void inputListCanContainUnsortedIntervals() {
        var input = List.of(ClosedInterval.of(1, 3), ClosedInterval.of(0, 1));
        var output = mergeIntervals.merge(input);

        assertFalse(output.isEmpty());
    }

    @Test
    void inputListCanContainDuplicates() {
        var input = List.of(ClosedInterval.of(1, 3), ClosedInterval.of(1, 3));
        var output = mergeIntervals.merge(input);

        assertEquals(1, output.size());
    }

    @Test
    void emptyInputReturnsEmptyLIst() {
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
    void mergeIntervalsNestedAndDuplicate() {
        var input = List.of(ClosedInterval.of(1, 10), ClosedInterval.of(2, 3), ClosedInterval.of(1, 10));
        var output = mergeIntervals.merge(input);

        assertEquals(List.of(ClosedInterval.of(1, 10)), output);
    }


}