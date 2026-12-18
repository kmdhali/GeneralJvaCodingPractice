package org.example.prictice_2026;

public class Palindrome_2_Pointer {

    static boolean isPalindrome(String string){

        char[] chars=string.toCharArray();
        int left=0;
        int right = chars.length-1;

        while (left < right){

            if(chars[left] != chars[right])
                return false;
            left++;
            right--;
        }

        return true;

    }

    public static void main(String... argc){
        System.out.println(isPalindrome(("")));
    }
}
