package org.saurabh.dsa.sliding_window.substring_concatination_all_words_30;

import java.util.*;

public class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> output = new ArrayList<>();
        Map<String, Integer> wordFrequency = new HashMap<>();
        int totalWords = words.length;

        for (String word : words){
            if(wordFrequency.containsKey(word)) {
                wordFrequency.put(word, wordFrequency.get(word) +1);
            } else {
                wordFrequency.put(word, 1);
            }
        }
        int i = 0;
        for (String word: words) {
            int validWords = 0;
            int startingIndex = s.indexOf(word, i);
            validWords ++;

            while()

        }

        return output;
    }
}
