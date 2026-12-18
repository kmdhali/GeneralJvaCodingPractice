package org.example.prictice_2026;

import java.util.Arrays;

public class Move_Zeros_2_End {

    static int[] movezeros(int[] number){

        int left=0;
        int right=number.length-1;

        while(left< right){
            if(number[left] == 0){
                number[left] = number[right];
                number[right] = 0;
                left++;
                right--;
            }else {
                left++;
            }

        }

        return number;
    }
    public static void main(String ... a){
        int[] number=new int[]{1,0, 2, 3, 0, 4, 4};
        movezeros(number);
        System.out.println(Arrays.toString(number));

    }
}
