package org.example;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class WorldFrequencyCounter {

    private final String separator;

    public WorldFrequencyCounter() {
        this(" ");
    }

    private WorldFrequencyCounter(String separator) {
        this.separator = separator;
    }

    //Time complexity discussion:
    // Same case here, it is an O(N) because we are iterating the array one by one
    public WordCount counts(String input) {
        if (input == null || input.isBlank()) {
            return new WordCount();
        }
        var words = input.split(separator);
        var counters = new HashMap<String, Integer>();

        for (String word : words) {
            var sanitizedWord = sanitize(word);
            var wordCount = counters.getOrDefault(sanitizedWord, 0) + 1;
            counters.put(sanitizedWord, wordCount);
        }

        return new WordCount(counters);
    }

    private String sanitize(String input) {
        return input.toLowerCase().strip().replaceAll("[^a-zA-Z]", "");
    }

    public class WordCount {

        private final Map<String, Integer> wordCount;

        public WordCount(Map<String, Integer> wordCount) {
            this.wordCount = new HashMap<>(wordCount);
        }

        public WordCount() {
            this.wordCount = new HashMap<>();
        }

        public int get(String searchedWord) {
            return this.wordCount.getOrDefault(sanitize(searchedWord), 0);
        }

        public boolean isEmpty() {
            return this.wordCount.isEmpty();
        }

        public MostFrequent mostFrequentWords(int numberOfMostFrequentWordsInOutput) {
            return new MostFrequent(wordCount, numberOfMostFrequentWordsInOutput);
        }
    }

    public static class MostFrequent {
        private final Map<String, Integer> wordCount;

        public MostFrequent(Map<String, Integer> wordCount, int numberOfMostFrequentWordsInOutput) {
            if (numberOfMostFrequentWordsInOutput < 0) {
                this.wordCount = new HashMap<>();
            } else {
                // I have to check StackOverflow to review how to convert a stream of entrysets back to a map
                // I have copied this expression: (Map.Entry::getKey, Map.Entry::getValue, (x, y) -> y, LinkedHashMap::new)

                //Time complexity discussion:
                // I think this method is O(N) because we are sorting a map in reverse order, then mapign each entry back to a linked hash map that preserves insert order. Stream sort implementation may be more efficient 0(log N) but mappign back I think is 0(N)
                this.wordCount = wordCount.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(numberOfMostFrequentWordsInOutput).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (x, y) -> y, LinkedHashMap::new));
            }
        }

        @Override
        public String toString() {
            return this.wordCount.toString();
        }
    }

}
