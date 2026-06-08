package com.dsa.slidingwindow;

/**
 * Maximum Sum Subarray of Size K
 *
 * Given an array of integers and a window size k,
 * find the maximum sum of any contiguous subarray of size k.
 *
 * Pattern: Fixed-size sliding window
 *   - Build the first window of size k
 *   - Slide: add nums[right], remove nums[right-k]
 *   - Track maximum at each step
 *
 * Time : O(n)
 * Space: O(1)
 */
public class MaxSumSubarrayK {

    public int maxSumSubarray(int[] nums, int k) {
        if (nums.length < k) return -1;

        // Build first window
        int windowSum = 0;
        for (int i = 0; i < k; i++)
            windowSum += nums[i];

        int maxSum = windowSum;

        // Slide the window
        for (int right = k; right < nums.length; right++) {
            windowSum += nums[right];          // add incoming element
            windowSum -= nums[right - k];      // remove outgoing element
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        MaxSumSubarrayK sol = new MaxSumSubarrayK();

        System.out.println(sol.maxSumSubarray(new int[]{2,1,5,1,3,2}, 3)); // 9  → [5,1,3]
        System.out.println(sol.maxSumSubarray(new int[]{2,3,4,1,5}, 2));   // 7  → [3,4]
        System.out.println(sol.maxSumSubarray(new int[]{-1,-2,-3,-4}, 2)); // -3 → [-1,-2]
        System.out.println(sol.maxSumSubarray(new int[]{5}, 1));           // 5
    }
}
