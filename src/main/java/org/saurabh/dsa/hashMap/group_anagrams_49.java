package org.saurabh.dsa.hashMap;

import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String s : strs){
            String key = getKey(s);
            anagramMap.computeIfAbsent(key, k-> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(anagramMap.values());

    }

    private String getKey(String s) {
        int[] frequency  = new int[26];
        for (char c: s.toCharArray()){
            frequency[c-'a']++;
        }
        return Arrays.toString(frequency);
    }
}
