package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class WordFrequencyCounter {

    private final String separator;

    public WordFrequencyCounter() {
        this("[ \t\n.,;:\r\f]");
    }

    private WordFrequencyCounter(String separator) {
        this.separator = separator;
    }

    // Time complexity discussion:
    // I think it is an O(L) where L is the length of the input string
    // I think it needs
    public WordCount counts(String input) {
        if (input == null || input.isBlank()) {
            return new WordCount();
        }
        var words = input.split(separator);
        var counters = new HashMap<String, Integer>();

        for (String word : words) {
            if (!word.strip().isBlank()) {
                var sanitizedWord = sanitize(word);
                var wordCount = counters.getOrDefault(sanitizedWord, 0) + 1;
                counters.put(sanitizedWord, wordCount);
            }
        }

        return new WordCount(counters);
    }

    private String sanitize(String input) {
        return input.toLowerCase(Locale.ROOT).strip();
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

        public TopN mostFrequentWords(int numberOfMostFrequentWordsInOutput) {
            return new TopN(wordCount, numberOfMostFrequentWordsInOutput);
        }

        public int numberOfUniqueWords() {
            return this.wordCount.size();
        }
    }

    public static class TopN {
        private final Map<String, Integer> wordCount;

        public TopN(Map<String, Integer> wordCount, int n) {
            if (n < 0) {
                this.wordCount = new HashMap<>();
            } else {
                // I have to check StackOverflow to review how to convert a stream of entrysets back to a map
                // I have copied this expression: (Map.Entry::getKey, Map.Entry::getValue, (x, y) -> y, LinkedHashMap::new)

                // Time complexity discussion:
                // I think this method is O(U) being U the number of unique words because we are sorting a map in reverse order, then mapping each entry back to a linked hash map that preserves insert order. Stream sort implementation may be more efficient 0(log N) but mapping back I think is 0(N)
                this.wordCount = wordCount.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(n).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (x, y) -> y, LinkedHashMap::new));
            }
        }

        @Override
        public String toString() {
            return this.wordCount.toString();
        }
    }
}