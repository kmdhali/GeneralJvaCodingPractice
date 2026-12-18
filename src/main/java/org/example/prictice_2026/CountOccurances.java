package org.example.prictice_2026;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CountOccurances {



private static Map<Character, Integer> countOccurances(String input){

    Map<Character, Integer> map=new HashMap<>();

    for(int i=0; i< input.length(); i++){

        char c= input.charAt(i);
        int count =map.getOrDefault(c, 0);
        map.put(c,++count);

    }

    return map;

}

public static void main(String... e){
    Map<Character,Integer> mp=countOccurances("aaaddddm");

    Set<Character> keys = mp.keySet();
    for(char key:keys){

        System.out.println(key +" : "+ mp.getOrDefault(key, 0));

    }


}

}
