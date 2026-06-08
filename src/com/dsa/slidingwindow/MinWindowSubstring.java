package com.dsa.slidingwindow;

import java.util.HashMap;
import java.util.Map;

/**
 * Minimum Window Substring  (LeetCode #76)
 *
 * Given strings s and t, return the minimum window substring of s
 * that contains all characters of t. Return "" if no such window exists.
 *
 * Pattern: Variable-size sliding window + two frequency maps
 *   - need:   required character frequencies from t
 *   - have:   current window character frequencies
 *   - formed: count of characters meeting their required frequency
 *   - Expand right until window is valid (formed == required)
 *   - Then shrink left to minimize window while still valid
 *
 * Time : O(|s| + |t|)
 * Space: O(|s| + |t|) for the frequency maps
 */
public class MinWindowSubstring {

    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty()) return "";

        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> have = new HashMap<>();

        for (char c : t.toCharArray())
            need.put(c, need.getOrDefault(c, 0) + 1);

        int required = need.size(); // distinct chars needed
        int formed   = 0;           // distinct chars currently satisfied
        int left     = 0;
        int minLen   = Integer.MAX_VALUE;
        int minLeft  = 0;

        for (int right = 0; right < s.length(); right++) {
            char rc = s.charAt(right);
            have.put(rc, have.getOrDefault(rc, 0) + 1);

            // Check if this character's requirement is now met
            if (need.containsKey(rc) && have.get(rc).equals(need.get(rc)))
                formed++;

            // Shrink window while all requirements are satisfied
            while (formed == required) {
                // Update minimum window
                if (right - left + 1 < minLen) {
                    minLen  = right - left + 1;
                    minLeft = left;
                }

                // Remove left character from window
                char lc = s.charAt(left);
                have.put(lc, have.get(lc) - 1);
                if (need.containsKey(lc) && have.get(lc) < need.get(lc))
                    formed--;

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLen);
    }

    public static void main(String[] args) {
        MinWindowSubstring sol = new MinWindowSubstring();

        System.out.println(sol.minWindow("ADOBECODEBANC", "ABC")); // "BANC"
        System.out.println(sol.minWindow("a", "a"));               // "a"
        System.out.println(sol.minWindow("a", "aa"));              // ""
        System.out.println(sol.minWindow("aa", "aa"));             // "aa"
        System.out.println(sol.minWindow("cabwefgewcwaefgcf", "cae")); // "cwae"
    }
}
