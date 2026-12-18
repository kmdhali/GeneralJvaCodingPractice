package org.example.prictice_2026;

public class SumOfDigits {

    static int sum(int number) {

        int lastDigit = 0;
        int value = number;
        int sum = 0;

        while (value > 0) {
            lastDigit = value % 10;
            sum += lastDigit;

            value /= 10;

        }
        return sum;
    }


    public static void main(String... str) {
        System.out.println(sum(0001));
    }

}
