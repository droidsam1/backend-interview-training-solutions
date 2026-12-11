package org.example;

import java.util.HashMap;
import java.util.Map;

public class WorldFrequencyCounter {

    private final String separator;

    public WorldFrequencyCounter() {
        this(" ");
    }

    private WorldFrequencyCounter(String separator) {
        this.separator = separator;
    }

    public Map<String, Integer> counts(String input) {
        if (input == null || input.isBlank()) {
            return new HashMap<>();
        }
        var words = input.split(separator);
        var counters = new HashMap<String, Integer>();

        for (String word : words) {
            var sanitizedWord = word.toLowerCase().strip().replaceAll("([,.?!¿<>+~-])", "");
            var wordCount = counters.getOrDefault(sanitizedWord, 0) + 1;
            counters.put(sanitizedWord, wordCount);
        }

        return counters;
    }
}
