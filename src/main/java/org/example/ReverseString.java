package org.example;

/**
 * 1. Reverse a String
 */
public class ReverseString {


    static String reverseString_1(String str) {

        StringBuilder sb = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    static String reverseString_2(String str) {

        char[] strch = str.toCharArray();
        char[] strRevChars = new char[strch.length];
        int len = strch.length;
        for (int i = 0; i <= len - 1; i++) {
            strRevChars[len - i - 1] = strch[i];
        }
        return new String(strRevChars);
    }

    static String reverseString_3(String str){
        return new StringBuilder(str).reverse().toString();
    }

    public static void main(String... a) {

        //System.out.println(reverseString_1(""));
        //System.out.println(reverseString_2("1234"));
        System.out.println(reverseString_3(null));

    }
}
