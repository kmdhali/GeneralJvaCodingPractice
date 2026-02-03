package org.example;


/*
    Find Missing Number
    Given numbers from 1..N with one missing, find the missing number.
    Input: [1,2,4,5]
    Output: 3
 */

import java.util.Arrays;

public class MisingNumber {


    /*
    Sort and scan
    Assumptio :  always start with 1 go to N .

     */
    public static int missingNo_1(int [] array ){
        Arrays.sort(array);

        for(int i=0; i< array.length; i++){
            if(array[i] != i+1){
                return i+1;
            }
        }

        return -1;
    }

    public static int missingNo_2(int [] array){

        return 1;
    }



    public static void main(String[] a){
        int[] array = {1,2,3,4,5,10};

        System.out.println(missingNo_1(array));

    }
}
