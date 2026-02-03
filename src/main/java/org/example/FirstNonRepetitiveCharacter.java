package org.example;

/*
    7. Find First Non-Repeating Character
    Return the first character in a string that does not repeat.
    Input: "swiss"
    Output: 'w'
 */

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepetitiveCharacter {

    public static char firstNonRepetitiveChar(String str){
        Map<Character, Integer> map= new HashMap<>();

        for(char char1 : str.toCharArray()){
            int count = map.getOrDefault(char1, 0);
            map.put(char1, ++count);
        }


        for(char char2 : str.toCharArray()) {
               int freq= map.get(char2);
               if(freq==1)
                   return char2;
        }

        return 0;


    }

    public static void main(String[] args) {

        System.out.println(firstNonRepetitiveChar("swisswi"));
    }
}
