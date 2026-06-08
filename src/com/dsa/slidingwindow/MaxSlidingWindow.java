package com.dsa.slidingwindow;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Sliding Window Maximum  (LeetCode #239)
 *
 * Given an array and window size k, return the maximum of each window.
 *
 * Pattern: Fixed-size sliding window + Monotonic Deque
 *   - Deque stores indices in decreasing order of their values
 *   - Front of deque = index of current window maximum
 *   - Remove from BACK  when back value <= current (maintain decreasing order)
 *   - Remove from FRONT when front index is outside the window
 *
 * Why O(n): each element is added and removed from deque at most once.
 *
 * Time : O(n)
 * Space: O(k) for the deque
 */
public class MaxSlidingWindow {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int[]        res = new int[nums.length - k + 1];
        Deque<Integer> dq = new ArrayDeque<>(); // stores indices
        int left = 0;
        int ri   = 0; // result index

        for (int right = 0; right < nums.length; right++) {

            // Remove indices from back whose values <= current value
            // (they can never be the maximum while current element exists)
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[right])
                dq.pollLast();

            dq.addLast(right);

            // Remove front index if it's outside the window
            if (dq.peekFirst() < left)
                dq.pollFirst();

            // Record maximum when window is full
            if (right - left + 1 == k) {
                res[ri++] = nums[dq.peekFirst()];
                left++;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        MaxSlidingWindow sol = new MaxSlidingWindow();

        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3)));
        // [3, 3, 5, 5, 6, 7]

        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{1}, 1)));
        // [1]

        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{9,11}, 2)));
        // [11]

        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{5,4,3,2,1}, 3)));
        // [5, 4, 3]
    }
}
