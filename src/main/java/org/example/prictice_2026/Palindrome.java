package org.example.prictice_2026;

public class Palindrome {


    private static boolean isPalindrome(String string) {

        char[] chars = string.toCharArray();

        for (int i = 0; i < chars.length / 2; i++) {

            if (chars[i] != chars[chars.length - 1 - i])
                return false;
        }
        return true;
    }

    public static void main(String[] argc) {
        System.out.println(isPalindrome("abbaabba"));
    }


}


