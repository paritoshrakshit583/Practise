package org.example.stream;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordFrequencyCounter {
    public static void main (String[] args) {
        String sentence = "the quick brown fox jumps over the lazy dog the fox runs";

        // Frequency of each word
        Map<String, Long> wordFreq = Arrays.stream(sentence.split(" "))
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(wordFreq);

        //sort by frequency descending (most common word first)
        Map<String, Long> sortedWordFreq = wordFreq.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2)-> e1,
                        LinkedHashMap::new
                ));
        System.out.println(sortedWordFreq);

        //Find the MOST frequent word only
        Optional<Map.Entry<String, Long>> mostFrequeentWord = wordFreq.entrySet().stream()
                .max(Map.Entry.comparingByValue());
        System.out.println(mostFrequeentWord.get());

    }
}
