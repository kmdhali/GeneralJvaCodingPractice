package org.example;

public class MaxInArray {

    public static int max(int [] array){

        int currentMax=Integer.MIN_VALUE;

        for (int i = 0; i< array.length; i++){
            if( currentMax < array[i])
                currentMax = array[i];
        }
        return currentMax;
    }

    public static void main(String ...a){
        System.out.println(max(new int[] {-1, -2, -3 , -999})

        );
    }
}
