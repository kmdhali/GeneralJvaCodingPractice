package org.example;

/*
    Group Words by Anagrams
    Given a list of words, group all anagrams together.
    Input: ["eat","tea","tan","ate","nat","bat"]
    Output:
    [
        [eat, tea, ate],
        [tan, nat],
        [bat]
    ]
 */


import java.util.*;

public class GroupWordsbyAnagrams {

    public static void  groupWordsByAnagram(List<String>  words){

        Map<String, List<String>> map= new HashMap<>();

        for (String word : words) {
            char[] charArray = word.toCharArray();

            Arrays.sort(charArray);
            String wordSorted = new String(charArray);

            if (!map.containsKey(wordSorted)) {

                List<String> list = new ArrayList<>();
                list.add(word);
                map.put(wordSorted, list);
            } else {
                List<String> anagramList = map.get(wordSorted);
                anagramList.add(word);
            }
        }

        Set<String> keys= map.keySet();

        Iterator<String> keyItr = keys.iterator();
        while (keyItr.hasNext()){
            String key = keyItr.next();
            List<String> anagram= map.get(key);
            System.out.println(anagram);
        }

        return;
    }

    public static void main(String[] s){

        groupWordsByAnagram(List.of("eat","tea","tan","ate","nat","bat"));

    }
}
