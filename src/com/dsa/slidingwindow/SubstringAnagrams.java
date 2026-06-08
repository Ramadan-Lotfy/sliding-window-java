package com.dsa.slidingwindow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Find All Anagrams in a String  (LeetCode #438)
 *
 * Given strings s and p, return all start indices of p's anagrams in s.
 *
 * Pattern: Fixed-size sliding window + int[26] frequency arrays
 *   - Build expected frequency array from p
 *   - Slide a window of size p.length() across s
 *   - At each step, compare window frequencies with expected
 *   - Arrays.equals() in O(26) = O(1) effectively
 *
 * Time : O(n) where n = s.length()
 * Space: O(1) — fixed size arrays of length 26
 */
public class SubstringAnagrams {

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (p.length() > s.length()) return result;

        int[] expected = new int[26];
        int[] window   = new int[26];

        // Build expected frequencies from p
        for (char c : p.toCharArray())
            expected[c - 'a']++;

        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            window[s.charAt(right) - 'a']++;

            // Window reached size of p
            if (right - left + 1 == p.length()) {
                if (Arrays.equals(window, expected))
                    result.add(left);

                // Remove leftmost character before sliding
                window[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        SubstringAnagrams sol = new SubstringAnagrams();

        System.out.println(sol.findAnagrams("cbaebabacd", "abc")); // [0, 6]
        System.out.println(sol.findAnagrams("abab", "ab"));        // [0, 1, 2]
        System.out.println(sol.findAnagrams("aaaa", "aa"));        // [0, 1, 2]
        System.out.println(sol.findAnagrams("af", "be"));          // []
    }
}
