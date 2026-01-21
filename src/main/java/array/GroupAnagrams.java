package array;

import java.util.*;
import java.util.stream.Collectors;

/*
Given an array of strings strs, group the anagrams together. You can return the answer in any order.



Example 1:

Input: strs = ["eat","tea","tan","ate","nat","bat"]

Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

Explanation:

There is no string in strs that can be rearranged to form "bat".
The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
Example 2:

Input: strs = [""]

Output: [[""]]

Example 3:

Input: strs = ["a"]

Output: [["a"]]
*
* */
public class GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<Integer>> anagramIndexMap = new HashMap<>();
        for(int i=0; i<strs.length; i++) {
            char[] charArray = strs[i].toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);
            if(anagramIndexMap.containsKey(key)) {
                anagramIndexMap.get(key).add(i);
            } else {
                int finalI = i;
                anagramIndexMap.put(key, new ArrayList<>(){{add(finalI);}});
            }

        }
        List<List<String>> result = anagramIndexMap.values().stream().map(indices -> {
            List<String> strList = new ArrayList<>();
            for(int i : indices) {
                strList.add(strs[i]);
            }
            return strList;
        }).collect(Collectors.toList());
        return result;
    }
}
