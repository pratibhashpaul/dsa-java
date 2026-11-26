package Strings.LongestSubstringWithoutRepeatingCharacters;

import java.util.HashMap;

public class longestSubstring {

    public int lengthOfLongestSubstring(String s) {

        int n = s.length();

        int left = 0;
        int right = 0;

        int maxLength = 0;

        // Store character and its latest index
        HashMap<Character, Integer> map = new HashMap<>();

        while (right < n) {

            char ch = s.charAt(right);

            // Check whether character repeats inside current window
            if (map.containsKey(ch) && map.get(ch) >= left) {

                left = map.get(ch) + 1;
            }

            // Update the latest index of the character
            map.put(ch, right);

            // Update the maximum substring length
            maxLength = Math.max(maxLength, right - left + 1);

            // Move right forward
            right++;
        }

        return maxLength;
    }

    public static void main(String[] args) {

        longestSubstring obj = new longestSubstring();

        String[] testCases = {
                "abcabcbb",
                "bbbbb",
                "pwwkew",
                "abba",
                "abcdef",
                ""
        };

        for (String s : testCases) {

            int result = obj.lengthOfLongestSubstring(s);

            System.out.println(
                    "Input: " + s + " | Output: " + result);
        }
    }
}
