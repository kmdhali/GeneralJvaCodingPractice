package org.example.prictice_2026;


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

    private static List<List<String>> getAnagramByGroup(String[] words) {


        Map<String, List<String>> groupMap = new HashMap<>();

        for (String word : words) {

            char[] chars = word.toCharArray();
            Arrays.sort(chars);

            String sortedWord = new String(chars);

            List<String> anagrams = groupMap.get(sortedWord);
            if (anagrams == null) {
                anagrams = new ArrayList<>();
            }

            anagrams.add(word);
            groupMap.put(sortedWord, anagrams);

        }


        Set<String> keySet = groupMap.keySet();

        List<List<String>> result = new ArrayList<>();

        for (String sortedWord : keySet) {
            result.add(groupMap.get(sortedWord));
        }

        return result;
    }

    public static void main(String... arg) {

        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = getAnagramByGroup(words);
        result.forEach(System.out::println);

    }

}
