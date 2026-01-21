package array;

import java.util.HashMap;
import java.util.Map;

/*
Given a string s, find the length of the longest substring without duplicate characters.

Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 

Constraints:

0 <= s.length <= 5 * 104
s consists of English letters, digits, symbols and spaces.

*/

public class LongestSubString {

  public int longestSubStringLength(String input) {
    Map<Character, Integer> charMap = new HashMap<>();
    int maxLength = 0;
    int start = 0;
    for (int end = 0; end < input.length(); end++) {
      char currentChar = input.charAt(end);
      if (charMap.containsKey(currentChar)) {
          start = Math.max(start, charMap.get(currentChar) + 1);
      }
      charMap.put(currentChar, end);
      maxLength = Math.max(maxLength, end - start + 1);
    }
    return maxLength;
  }

  public static void main(String args[]) {
    LongestSubString problem = new LongestSubString();
    int longestSubStrSize = 0;
    longestSubStrSize = problem.longestSubStringLength("tmmzuxt");
    System.out.println(longestSubStrSize);
    longestSubStrSize = problem.longestSubStringLength("bbbbb");
    System.out.println(longestSubStrSize);
    longestSubStrSize = problem.longestSubStringLength("pwwkew");
    System.out.println(longestSubStrSize);
  }
}
