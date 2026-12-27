package org.saurabh.dsa.ds_basics;

import java.util.*;

public class Solution {

    public static void main(String[] args) {
        //Stack

        Stack<Integer> myStack = new Stack<>();
        myStack.push(5);

        if(!myStack.empty()){
            System.out.println("Stack element : " + myStack.peek() + " - " + myStack.pop() + " Size : " + myStack.size());
        }

        //List

        // Fast initialization, immutable list
        List<Integer> immutable = List.of(1, 2, 3, 4, 5, 6, 7, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);

        //Mutable. Copies all elements of immutable list to mutable list
        List<Integer> mutable = new ArrayList<>(immutable);

        mutable.add(5);
        mutable.size();

        //Inplace reversal
        Collections.reverse(mutable);


        TreeMap<Integer, Integer> treeMap = new TreeMap<>(Comparator.comparingInt(x->x));

        System.out.println("Original : " + mutable);

        int[][] array2D = new int[10][10];

        Arrays.sort(array2D, Comparator.<int[]>comparingInt(x->-x[0]).thenComparing(x->-x[1]));

        int i = 0;
        while(i < intervals.size()){
            int start = intervals[i][0];
            int end = intervals[i][1];
            i++;
            while(intervals[i][0]<=end){
                end = Math.max(end, intervals[i][1])
            }
            output.append(new int[]{start,end});
        }


        Deque<Integer> queue = new ArrayDeque<>();
        queue.off()


    }
}
