package org.example;

/*
    Find Second Largest Number
    Find the second largest element in an array.
    Input: [10, 5, 20, 8]
    Output: 10
*/

public class SecondLargestNumber {

    static public int secondLargestNo(int[] array) {

        int largest = 0;
        int sec_largest = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                largest = array[i];
                sec_largest = largest;
            }
        }
        return sec_largest;
    }

    public  static void main(String [] s){
        int [] array= { 2, 5, 1, 7, 22, 55, 1, 33, 5 };
        System.out.println(secondLargestNo(array));
    }
}