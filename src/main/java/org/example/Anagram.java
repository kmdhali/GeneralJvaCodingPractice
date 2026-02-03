package org.example;

import java.util.*;

public class Anagram {

    /*
    sort both strings and then compare
     */
    public static boolean anagram_2(String str1, String str2) {

        if (str1.length() != str2.length()) return false;

        char[] chars1 = str1.toCharArray();
        Arrays.sort(chars1);
        String str1Sorted = new String(chars1);

        char[] chars2 = str2.toCharArray();
        Arrays.sort(chars2);
        String str2Sorted = new String(chars2);

        int same = str1Sorted.compareTo(str2Sorted);

        if (same == 0)
            return true;
        else
            return false;

    }

    public static void main(String... s){
        System.out.println("Anagram : "+anagram_2("sleep","speea"));
    }

}
