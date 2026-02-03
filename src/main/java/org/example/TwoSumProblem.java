package org.example;


/*
    8. Two Sum Problem
    Given an array and a target sum, return indices of two numbers that add up to the target.
    Input: [2,7,11,15], target = 9
    Output: [0,1]
*/

import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {

    public static int[] twoSumProblem_Bruteforce(int[] array, int target) {

        //int[] result = new int[2];
        int[] result = {-1, -1};

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (target == array[i] + array[j]) {
                    result[0] = i;
                    result[1] = j;
                    return result;
                }
            }
        }
        return result;
    }


    /*
    https://www.youtube.com/shorts/IO_WOjr_xy8
     */

    public static int[] twoSumProblem_Hashmap(int[] array, int target) {

        Map<Integer, Integer> map = new HashMap<>();
        int[] result = {-1, -1};

        for (int i = 0; i < array.length; i++) {
            int need = target - array[i];

            if (map.containsKey(need)) {
                result[0] = map.get(need);
                result[1] = i;
                return result;

            } else {
                map.put(array[i], i);
            }
        }
        return result;
    }


    public static void main(String... str) {
        int[] input = new int[]{3, 2, 4, 6};

        //int[] ints = twoSumProblem_Bruteforce(input, 99);
        int[] ints = twoSumProblem_Hashmap(input, 99);

        System.out.println("Indexes are here ...");
        System.out.println(ints[0]);
        System.out.println(ints[1]);

    }
}

