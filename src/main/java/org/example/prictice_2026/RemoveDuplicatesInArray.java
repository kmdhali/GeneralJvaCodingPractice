package org.example.prictice_2026;

/*
    6. Remove Duplicates from Array
    Given an integer array, return a new array with duplicates removed
    ->While preserving order.
    Input: [1,2,2,3,4,3]
    Output: [1,2,3,4]
 */

import java.util.*;

public class RemoveDuplicatesInArray {

    private static int[] remove(int[] nos){

        Set<Integer> set= new HashSet<>();
        List<Integer>  list =  new ArrayList<>();


        for(int number : nos){
            boolean added=set.add(number);
            if(added){
                list.add(number);
            }
        }

        int[] newArray= new int[list.size()];

        for(int i = 0; i< newArray.length; i++){
            newArray[i] =  list.get(i);
        }

        return newArray;

    }


    public static void main(String[] argc) {
        int [] array = new int[]{1, 2, 2, 3, 4, 5, 6};
        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.toString(remove(array)));
    }

}
