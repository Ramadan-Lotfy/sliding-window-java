package com.dsa.slidingwindow;

/**
 * Longest Repeating Character Replacement  (LeetCode #424)
 *
 * Given a string and integer k, you can replace at most k characters.
 * Return the length of the longest substring with all same characters.
 *
 * Pattern: Variable-size sliding window + int[26] + highest frequency tracking
 *   - Key insight: replacements needed = window_size - highest_freq
 *   - If replacements needed > k → shrink window
 *   - Window never shrinks below its historical maximum size
 *
 * Time : O(n)
 * Space: O(1) — fixed size array of 26
 */
public class LongestRepeatingCharReplacement {

    public int characterReplacement(String s, int k) {
        int[] freq        = new int[26];
        int   highestFreq = 0;
        int   left        = 0;
        int   maxLen      = 0;

        for (int right = 0; right < s.length(); right++) {
            int rc = s.charAt(right) - 'A';
            freq[rc]++;
            highestFreq = Math.max(highestFreq, freq[rc]);

            // Characters to replace = window size - most frequent char count
            int replacementsNeeded = (right - left + 1) - highestFreq;

            if (replacementsNeeded > k) {
                // Shrink window from left
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            // Window size either grew or stayed same — always valid to update
            maxLen = right - left + 1;
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestRepeatingCharReplacement sol = new LongestRepeatingCharReplacement();

        System.out.println(sol.characterReplacement("AABABBA", 1)); // 4 → "AABA" or "ABBB"
        System.out.println(sol.characterReplacement("ABAB", 2));    // 4 → replace both B or A
        System.out.println(sol.characterReplacement("AAAA", 0));    // 4 → already uniform
        System.out.println(sol.characterReplacement("AABABBA", 0)); // 2 → "AA"
    }
}
