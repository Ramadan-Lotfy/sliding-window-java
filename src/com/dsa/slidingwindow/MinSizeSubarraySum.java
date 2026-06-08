package com.dsa.slidingwindow;

/**
 * Minimum Size Subarray Sum  (LeetCode #209)
 *
 * Given an array of positive integers and a target, return the minimum
 * length of a contiguous subarray whose sum >= target. Return 0 if none.
 *
 * Pattern: Variable-size sliding window
 *   - Expand right: add nums[right] to windowSum
 *   - While windowSum >= target: update answer, shrink from left
 *   - Greedy shrink: always try to minimize the valid window
 *
 * Time : O(n)
 * Space: O(1)
 */
public class MinSizeSubarraySum {

    public int minSubArrayLen(int target, int[] nums) {
        int left      = 0;
        int windowSum = 0;
        int minLen    = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];

            // Shrink window as long as sum meets target
            while (windowSum >= target) {
                minLen    = Math.min(minLen, right - left + 1);
                windowSum -= nums[left];
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    public static void main(String[] args) {
        MinSizeSubarraySum sol = new MinSizeSubarraySum();

        System.out.println(sol.minSubArrayLen(7, new int[]{2,3,1,2,4,3})); // 2 → [4,3]
        System.out.println(sol.minSubArrayLen(4, new int[]{1,4,4}));        // 1 → [4]
        System.out.println(sol.minSubArrayLen(11, new int[]{1,1,1,1,1,1,1,1})); // 0
        System.out.println(sol.minSubArrayLen(15, new int[]{1,2,3,4,5}));   // 5
    }
}
