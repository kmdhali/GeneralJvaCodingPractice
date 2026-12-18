package org.example.prictice_2026;

/*
    8. Two Sum Problem
    Given an array and a target sum, return indices of two numbers that add up to the target.
    Input: [2,7,11,15], target = 9
    Output: [0,1]
*/

import java.util.HashMap;
import java.util.Map;

public class TwoSumProbleem_Hashset {


    static int[] find2sum(int[] array, int target) {

        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[]{-1, -1};

        for (int left = 0; left < array.length; left++) {
            int current = array[left];
            int needed = target - current;

            if (map.containsKey(needed)) {
                result[0] = map.get(needed);
                result[1] = left;
                return result;
            } else {
                map.put(current, left);
            }
        }
        return result;
    }



    public static void main(String... str) {
        int[] input = new int[]{13, 3, 2, 4, 6};

        //int[] ints = twoSumProblem_Bruteforce(input, 99);
        int[] ints = find2sum(input, 6);

        System.out.println("Indexes are here ...");
        System.out.println(ints[0]);
        System.out.println(ints[1]);

    }
}
