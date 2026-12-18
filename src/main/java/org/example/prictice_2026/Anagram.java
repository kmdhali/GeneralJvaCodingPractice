package org.example.prictice_2026;

import java.util.Arrays;

public class Anagram {


    private static boolean anagram(String str1, String str2){

        char[] strchars1 = str1.toCharArray();
        char[] strchars2 =  str2.toCharArray();

        Arrays.sort(strchars1);
        Arrays.sort(strchars2);

        String newSorted1 = new String(strchars1);
        String newSorted2 = new String(strchars2);

        int result =newSorted1.compareTo(newSorted2);

        if(result == 0)
            return true;
        else
            return false;

    }

    public static void main(String[]  argc){
        System.out.println("Hi..." + anagram("str1", "str"));
    }
}
