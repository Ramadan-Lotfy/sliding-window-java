package com.dsa.slidingwindow;

import java.util.HashSet;
import java.util.Set;

/**
 * Longest Substring Without Repeating Characters  (LeetCode #3)
 *
 * Given a string, find the length of the longest substring
 * without repeating characters.
 *
 * Pattern: Variable-size sliding window + HashSet
 *   - Expand right: add s[right] to window
 *   - If duplicate found: shrink left until duplicate is gone
 *   - Track maximum valid window size
 *
 * Time : O(n) — each character added and removed at most once
 * Space: O(min(n, alphabet)) for the set
 */
public class LongestSubstringNoRepeat {

    public int lengthOfLongestSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int left   = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // Shrink window until no duplicate
            while (window.contains(c)) {
                window.remove(s.charAt(left));
                left++;
            }

            window.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestSubstringNoRepeat sol = new LongestSubstringNoRepeat();

        System.out.println(sol.lengthOfLongestSubstring("abcabcbb")); // 3 → "abc"
        System.out.println(sol.lengthOfLongestSubstring("bbbbb"));    // 1 → "b"
        System.out.println(sol.lengthOfLongestSubstring("pwwkew"));   // 3 → "wke"
        System.out.println(sol.lengthOfLongestSubstring(""));         // 0
        System.out.println(sol.lengthOfLongestSubstring("abcdef"));   // 6
    }
}
