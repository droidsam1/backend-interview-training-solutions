package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WordFrequencyCounterTest {

    final WordFrequencyCounter counter = new WordFrequencyCounter();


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
        assertEquals(2, counters.numberOfUniqueWords());
        assertEquals(1, counters.get("hello"));
        assertEquals(1, counters.get("world"));
    }

    @Test
    void shouldReturnCounterForMultipleWordsMultipleTimes() {
        var counters = counter.counts("hello world hello java");
        assertEquals(3, counters.numberOfUniqueWords());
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

    @Test
    void shouldCountCaseInsensitiveWords() {
        var sentence = "hello Hello HEllo HELLo HELLO hELLO heLlO hELlO";

        var counters = counter.counts(sentence);
        assertEquals(1, counters.numberOfUniqueWords());
        assertEquals(8, counters.get("hello"));
    }

    @Test
    void shouldCountCaseInsensitiveInput() {
        var sentence = "hello Hello HEllo HELLo HELLO hELLO heLlO hELlO";

        var counters = counter.counts(sentence);
        assertEquals(8, counters.get("HEllO"));
    }

    @Test
    void shouldHandleMultipleConsecutiveSpaces() {
        var sentence = "ai ai          ai             ai";

        var counters = counter.counts(sentence);
        assertEquals(1, counters.numberOfUniqueWords());
        assertEquals(4, counters.get("ai"));
    }

    @Test
    void shouldHandlePunctuation() {
        var sentence = "ai. ai, ai; ai          ai... ai";

        var counters = counter.counts(sentence);
        assertEquals(1, counters.numberOfUniqueWords());
        assertEquals(6, counters.get("ai"));
    }

    @Test
    void shouldHandleTabsAndLineBreaks() {
        var sentence = """
                ai  ai  ai
                ai ai
                ai
                ai
                """;

        var counters = counter.counts(sentence);
        assertEquals(7, counters.get("ai"));
    }

    @Test
    void shouldHandleTabsAsSeparators(){
        var sentence = "ai\tai\tai";

        var counters = counter.counts(sentence);
        assertEquals(3, counters.get("ai"));
    }

    @Test
    void shouldHandleBreakLinesAsSeparators(){
        var sentence = """
                ai
                ai
                ai
                """;

        var counters = counter.counts(sentence);
        assertEquals(3, counters.get("ai"));
    }

    @Test
    // output format and type not specified in the requirements
    void shouldReturnMostFrequentWords() {
        var counters = counter.counts("hello world, hello java. Hello Java");
        var numberOfMostFrequentWordsInOutput = 3;

        assertEquals("{hello=3, java=2, world=1}", counters.mostFrequentWords(numberOfMostFrequentWordsInOutput).toString());
    }
    @Test
        // output format and type not specified in the requirements
    void shouldReturnMostFrequentWordsOnly() {
        var counters = counter.counts("hello world, hello java. Hello Java");
        var numberOfMostFrequentWordsInOutput = 2;

        assertEquals("{hello=3, java=2}", counters.mostFrequentWords(numberOfMostFrequentWordsInOutput).toString());

    }

}