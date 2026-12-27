package org.saurabh.dsa.companies.linkedin.nested_list_weight_sum_364;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */
class Solution {
    public int depthSumInverse(List<NestedInteger> nestedList) {
        int maxDepth = findDepth(nestedList, 0); //[[1,1],2,[1,1]]

        return getTotal(nestedList, maxDepth);
    }

    private int getTotal(List<NestedInteger> nestedList, int maxDepth) {
        List<Integer> total = new ArrayList<>(Collections.singleton(0));

        getTotal(nestedList, maxDepth, total, 1);

        return total.get(0);
    }

    private void getTotal(List<NestedInteger> nestedList, int maxDepth, List<Integer> total, int currentDepth) {
        for(NestedInteger i : nestedList){
            if( i.isInteger()){
                int sum = total.get(0) + i.getInteger()*(maxDepth - currentDepth+1);
                total.set(0, sum);
            } else{
                getTotal(i.getList(), maxDepth, total, currentDepth+1);
            }class Solution {
    public int depthSumInverse(List<NestedInteger> nestedList) {
        int maxDepth = findDepth(nestedList, 0); //[[1,1],2,[1,1]]

        return getTotal(nestedList, maxDepth);
    }

    private int getTotal(List<NestedInteger> nestedList, int maxDepth) {
        List<Integer> total = new ArrayList<>(Collections.singleton(0));

        getTotal(nestedList, maxDepth, total, 1);

        return total.get(0);
    }

    private void getTotal(List<NestedInteger> nestedList, int maxDepth, List<Integer> total, int currentDepth) {
        for(NestedInteger i : nestedList.getList()){
            if( i.isInteger()){
                int sum = total.get(0) + i.getInteger()*(maxDepth - currentDepth+1);
                total.set(0, sum);
            } else{
                getTotal(i.getList(), maxDepth, total, currentDepth+1);
            }
        }
    }

    private int findDepth(List<NestedInteger> nestedList, int currentDepth) { //[[1,1],2,[1,1]]
        int maxDepth = currentDepth;
        if(nestedList.size() > 0){
            currentDepth++;
            for(NestedInteger i : nestedList.getList()){
                if( ! i.isInteger()){
                    int depth = findDepth(i.getList(), currentDepth);
                    maxDepth = Math.max(depth, maxDepth);
                }
            }
            maxDepth = Math.max(currentDepth, maxDepth);
        }
        return maxDepth;
    }
}
        }
    }

    private int findDepth(List<NestedInteger> nestedList, int currentDepth) { //[[1,1],2,[1,1]]
        int maxDepth = currentDepth;
        if(nestedList.size() > 0){
            currentDepth++;
            for(NestedInteger i : nestedList){
                if( ! i.isInteger()){
                    int depth = findDepth(i.getList(), currentDepth);
                    maxDepth = Math.max(depth, maxDepth);
                }
            }
            maxDepth = Math.max(currentDepth, maxDepth);
        }
        return maxDepth;
    }
}