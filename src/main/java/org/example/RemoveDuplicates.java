package org.example;

/*
    6. Remove Duplicates from Array
    Given an integer array, return a new array with duplicates removed while preserving order.
    Input: [1,2,2,3,4,3]
    Output: [1,2,3,4]
 */

import java.util.*;

public class RemoveDuplicates {

    /*
     Approach 1
     Set and List Combo
     */
    public static int[] removeDuplicate(int[] array) {

        Set<Integer> uniqueSet = new HashSet<>();
        List<Integer> list = new ArrayList<>();

        for(int val : array){
            boolean newItem = uniqueSet.add(val);
            if (newItem)
                list.add(val);
        }

        int[] newArray = new int[uniqueSet.size()];

        int i = 0;
        for (int val : list) {
            newArray[i++] = val;
        }
        return newArray;
    }


    /*

     */
    public static int[] removedDuplicates_2(int[]  array){

        return null;
    }

    public static void main(String[] a) {

        int[] array = {1, 1, 2, 2, 3, 4};
        int[] uniqueArray = removeDuplicate(array);

        System.out.println("Original : " +Arrays.toString(array));
        System.out.println("Duplicate removed    : " +Arrays.toString(uniqueArray));

    }
}
