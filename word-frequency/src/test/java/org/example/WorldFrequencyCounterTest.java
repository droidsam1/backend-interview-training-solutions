package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorldFrequencyCounterTest {

    final WorldFrequencyCounter counter = new WorldFrequencyCounter();


    @Test
    void shouldReturnEmptyResultsForNullOrEmptyInputs() {
        assertTrue(counter.counts(null).isEmpty());
        assertTrue(counter.counts("").isEmpty());
    }

    @Test
    void shouldReturnCounterForSimpleWord() {
        assertEquals(1, counter.counts("a").get("a"));
    }

    @Test
    void shouldReturnCounterForMultipleWords() {
        var counters = counter.counts("hello world");
        assertEquals(1, counters.get("hello"));
        assertEquals(1, counters.get("world"));
    }

    @Test
    void shouldReturnCounterForMultipleWordsMultipleTimes() {
        var counters = counter.counts("hello world hello java");
        assertEquals(2, counters.get("hello"));
        assertEquals(1, counters.get("world"));
        assertEquals(1, counters.get("java"));
    }

    @Test
    void shouldReturnCounterForMultipleWordsMultipleTimesWithSeparators() {
        var counters = counter.counts("hello world, hello java. Hello Java");
        assertEquals(3, counters.get("hello"));
        assertEquals(1, counters.get("world"));
        assertEquals(2, counters.get("java"));
    }

}