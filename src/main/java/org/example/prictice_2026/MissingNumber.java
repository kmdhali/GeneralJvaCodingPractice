package org.example.prictice_2026;


/*
    Find Missing Number
    Given numbers from 1..N with one missing, find the missing number.
    Input: [1,2,4,5]
    Output: 3
 */


public class MissingNumber {

    private int findIt(int[] array){

        for(int i=0; i< array.length; i++){
            if( array[i] !=  i+1)
                return i+1;
        }
        return -1;
    }

}
