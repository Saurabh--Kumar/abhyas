package org.saurabh.dsa.sliding_window.minumum_window_substring_76;

import java.util.*;

public class Solution {
    public String minWindow(String s, String t) {

        if(t.length()>s.length()){
            return "";
        }

        if(s.equals(t)){
            return s;
        }

        Map<Character, Integer> charCount = new HashMap<>();

        for(char c : t.toCharArray()){
            charCount.put(c, charCount.getOrDefault(c, 0) +1);
        }

        int start = 0;
        int end = 0;
        int totalCharsToMatch = t.length();

        int minLength = Integer.MAX_VALUE;
        int minStart =0 , minEnd = 0;

        char[] source = s.toCharArray();

        for(end = 0; end < s.length(); end++){
            if(charCount.containsKey(source[end])){
                charCount.put(source[end], charCount.get(source[end])-1);
                if(charCount.get(source[end]) >=0) {
                    totalCharsToMatch--;
                }
                if(totalCharsToMatch==0){
                    for(; start<=end; start++){
                        if(minLength > end-start+1){
                            minLength = end-start+1;
                            minEnd = end;
                            minStart = start;
                        }
                        char key = source[start];
                        if(!charCount.containsKey(key)) {continue;}
                        charCount.put(key, charCount.get(key)+1);
                        if(charCount.get(key) > 0) {
                            totalCharsToMatch++;
                            break;
                        }
                    }
                }
            }
        }

        if(minLength == Integer.MAX_VALUE){
            return "";
        }
        return s.substring(minStart, minEnd+1);

    }



    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        if(target == 0){
            return new ArrayList<>();
        }

        List<List<Integer>> result = new ArrayList<>();

        Deque stack = new ArrayDeque();

        backtrack(candidates, result, stack, target);

        return result;
    }

    private void backtrack(int[] candidates, List<List<Integer>> result, Deque stack, int target) {
        if(target == 0) {
            result.add(stack.stream().toList());
            return;
        }
        if(target < 0){
            return;
        }

        for(int num : candidates){
            stack.offerLast(num);
            backtrack(candidates, result, stack, target-num);
            stack.pollLast();
        }

    }
}
