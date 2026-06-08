package com.dsa.slidingwindow;

import java.util.HashMap;
import java.util.Map;

/**
 * Longest Substring with At Most K Distinct Characters  (LeetCode #340)
 *
 * Given a string and integer k, return the length of the longest
 * substring that contains at most k distinct characters.
 *
 * Pattern: Variable-size sliding window + HashMap (frequency map)
 *   - Expand right: increment freq of s[right]
 *   - If distinct chars > k: shrink left, decrement freq, remove if 0
 *   - Track maximum valid window size
 *
 * Time : O(n)
 * Space: O(k) for the frequency map
 */
public class LongestSubstringKDistinct {

    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        if (k == 0) return 0;

        Map<Character, Integer> freq = new HashMap<>();
        int left   = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char rc = s.charAt(right);
            freq.put(rc, freq.getOrDefault(rc, 0) + 1);

            // Shrink until at most k distinct characters
            while (freq.size() > k) {
                char lc = s.charAt(left);
                freq.put(lc, freq.get(lc) - 1);
                if (freq.get(lc) == 0)
                    freq.remove(lc);
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestSubstringKDistinct sol = new LongestSubstringKDistinct();

        System.out.println(sol.lengthOfLongestSubstringKDistinct("eceba", 2));  // 3 → "ece"
        System.out.println(sol.lengthOfLongestSubstringKDistinct("aa", 1));     // 2 → "aa"
        System.out.println(sol.lengthOfLongestSubstringKDistinct("aabbcc", 2)); // 4 → "aabb" or "bbcc"
        System.out.println(sol.lengthOfLongestSubstringKDistinct("abcdef", 3)); // 3 → "abc"
        System.out.println(sol.lengthOfLongestSubstringKDistinct("abc", 0));    // 0
    }
}
