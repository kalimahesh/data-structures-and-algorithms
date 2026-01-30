package leetcode;

import java.util.HashMap;
import java.util.Map;

public class LengthOfLongestSubstring {
    public static int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> indexMap = new HashMap<>();
        int maxLength = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            if (indexMap.containsKey(s.charAt(right))) {
                left = Math.max(left, indexMap.get(s.charAt(right)) + 1);
            }
            indexMap.put(s.charAt(right), right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        int output = lengthOfLongestSubstring(s);
        System.out.println(output);
    }
}
