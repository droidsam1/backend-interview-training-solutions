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

        public NmostFrequent mostFrequentWords(int numberOfMostFrequentWordsInOutput) {
            return new NmostFrequent(wordCount);
        }
    }

    public class NmostFrequent {
        private final Map<String, Integer> wordCount;

        public NmostFrequent(Map<String, Integer> wordCount) {
            // I have to check stackoverflow to review how to convert a stream of entrysets back to a map
            // I have copied this expression: (Map.Entry::getKey, Map.Entry::getValue, (x, y) -> y, LinkedHashMap::new)
            this.wordCount = wordCount.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (x, y) -> y, LinkedHashMap::new));

        }

        @Override
        public String toString() {
            return this.wordCount.toString();
        }
    }

}
