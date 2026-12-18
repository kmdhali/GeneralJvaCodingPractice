package org.example.prictice_2026;

/*
    7. Find First Non-Repeating Character
    Return the first character in a string that does not repeat.
    Input: "swiss"
    Output: 'w'
 */

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepetitiveCharacter {


    private static char findFirst(String input) {

        Map<Character, Integer> charMap = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            int count = charMap.getOrDefault(c, 0);

            charMap.put(c, ++count);

        }


        for (int i = 0; i < input.length(); i++) {
            Integer value = charMap.get(input.charAt(i));
            if (value.compareTo(1) == 0) {

                return input.charAt(i);
            }
        }
        return 0;
    }


    public static void main(String[] args) {

        System.out.println(findFirst("1112233344556677"));
    }

}
