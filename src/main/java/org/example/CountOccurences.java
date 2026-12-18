package org.example;

import com.sun.nio.sctp.AbstractNotificationHandler;

import java.util.HashMap;
import java.util.Map;

/**
 * 4. Count Occurrences of Characters
 * Count frequency of each character in a string.
 * Input: "banana"
 * Output: {b=1, a=3, n=2}
 */

public class CountOccurences {

    public static Map<Character, Integer> countOccurrences(String str) {

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            int count = map.getOrDefault(str.charAt(i), 0);
            map.put(str.charAt(i), ++count);
        }
        return map;
    }


    public static Map<Character, Integer> countOccurrences_2(String str) {

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            if (map.containsKey(str.charAt(i)))
                map.put(str.charAt(i), map.get(str.charAt(i)) + 1);
            else
                map.put(str.charAt(i), 1);
        }
        return map;
    }


    public static void main(String... arg) {

        //System.out.println(countOccurrences("aaabcc"));
        System.out.println(countOccurrences_2("aaabcc"));
    }

}


/**
 * Ask this to chatgpt and practice other ways like computeifabscent, map.merge etc.
 *
 * is there other ways as well for these two :
 * int count = map.getOrDefault(ch, 0); map.put(ch, count + 1);
 */