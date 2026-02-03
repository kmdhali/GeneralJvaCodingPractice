package org.example;


/*
    1. Sum of Digits
    Given an integer, return the sum of its digits.
    Input: 1234
    Output: 10
 */

public class SumOfDigits {

    public static int sumOfDigits(int val) {
        int sum = 0;
        int reminder = 0;
        while (val > 0) {
            reminder = val % 10;
            val = val / 10;

            sum += reminder;
        }
        return sum;
    }

    public static  void main(String [] s){
        System.out.println(sumOfDigits(1234));
    }


}
