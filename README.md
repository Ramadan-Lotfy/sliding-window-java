# Sliding Window Patterns in Java

A clean, well-documented collection of the most important sliding window patterns in Java — built while working through coding interview preparation.

Every file is self-contained, runnable, and includes inline explanations, the key insight behind each algorithm, complexity analysis, and full test cases.

---

## Table of Contents

- [What is Sliding Window?](#what-is-sliding-window)
- [The Two Types](#the-two-types)
- [Window State Cheat Sheet](#window-state-cheat-sheet)
- [Problems](#problems)
  - [1. Maximum Sum Subarray of Size K](#1-maximum-sum-subarray-of-size-k)
  - [2. Longest Substring Without Repeating Characters](#2-longest-substring-without-repeating-characters)
  - [3. Longest Substring with K Distinct Characters](#3-longest-substring-with-k-distinct-characters)
  - [4. Minimum Window Substring](#4-minimum-window-substring)
  - [5. Find All Anagrams in a String](#5-find-all-anagrams-in-a-string)
  - [6. Longest Repeating Character Replacement](#6-longest-repeating-character-replacement)
  - [7. Sliding Window Maximum](#7-sliding-window-maximum)
  - [8. Minimum Size Subarray Sum](#8-minimum-size-subarray-sum)
- [Complexity Summary](#complexity-summary)
- [Signal Phrases](#signal-phrases)
- [Running the Code](#running-the-code)

---

## What is Sliding Window?

A sliding window is a contiguous subarray or substring that moves across the data from left to right. Instead of recomputing the answer for each window from scratch, you **maintain a running state** — adding the new right element and removing the old left element as the window slides.

```
Array: [2, 1, 5, 1, 3, 2]   k = 3

Naive O(nk): recompute sum of every window
  [2,1,5]=8  [1,5,1]=7  [5,1,3]=9  [1,3,2]=6

Sliding window O(n): update incrementally
  sum=8 → 8-2+1=7 → 7-1+3=9 → 9-5+2=6
```

**Why O(n):** each element enters the window exactly once (right++) and leaves exactly once (left++). Total work = O(2n) = O(n).

---

## The Two Types

### Type 1 — Fixed Size Window

```
Window size is always exactly k.
Both left and right advance together.

[_, _, _, _]  k=4
  →  →  →  →

Template:
  Build first window of size k
  Slide: windowState += nums[right]
         windowState -= nums[right - k]
         update answer
```

```java
// Build first window
for (int i = 0; i < k; i++) state += nums[i];
int answer = state;

// Slide
for (int right = k; right < nums.length; right++) {
    state += nums[right];
    state -= nums[right - k];
    answer = Math.max(answer, state);
}
```

---

### Type 2 — Variable Size Window

```
Window grows until constraint is violated.
Left shrinks to restore validity.
Right always advances.

[_,_,_,_,_]  constraint: distinct chars <= k
  L   R→

Template:
  for each right:
    add s[right] to window state
    while constraint violated:
      remove s[left] from window state
      left++
    update answer with right - left + 1
```

```java
int left = 0;
for (int right = 0; right < s.length(); right++) {
    // expand: update state with s.charAt(right)
    while (/* constraint violated */) {
        // shrink: update state with s.charAt(left)
        left++;
    }
    maxLen = Math.max(maxLen, right - left + 1);
}
```

---

## Window State Cheat Sheet

| State needed | Data structure | Use case |
|---|---|---|
| Running sum | `int` | Numeric subarrays |
| Character frequencies | `int[26]` | Alphabet-only strings |
| General frequencies | `HashMap<Character, Integer>` | Unicode, multiple char types |
| Unique characters | `HashSet<Character>` | No-repeat constraint |
| Window maximum/minimum | Monotonic `Deque<Integer>` | Max/min queries per window |

---

## Problems

### 1. Maximum Sum Subarray of Size K

**File:** [`src/com.dsa.slidingwindow/MaxSumSubarrayK.java`](src/com/dsa/slidingwindow/MaxSumSubarrayK.java)
**Pattern:** Fixed window
**Difficulty:** Easy

```
nums = [2, 1, 5, 1, 3, 2]   k = 3

window:  [2,1,5]=8  [1,5,1]=7  [5,1,3]=9  [1,3,2]=6
answer:  9  (window [5,1,3])

Each step: windowSum += nums[right] - nums[right-k]
```

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

### 2. Longest Substring Without Repeating Characters

**File:** [`src/com.dsa.slidingwindow/LongestSubstringNoRepeat.java`](src/com/dsa/slidingwindow/LongestSubstringNoRepeat.java)
**LeetCode:** [#3](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
**Pattern:** Variable window + HashSet
**Difficulty:** Medium

```
s = "abcabcbb"

right=0: add 'a' → {a}        len=1
right=1: add 'b' → {a,b}      len=2
right=2: add 'c' → {a,b,c}    len=3
right=3: 'a' in set! shrink left until removed
         remove 'a', left=1 → {b,c,a}  len=3
...
answer: 3
```

| Time | Space |
|------|-------|
| O(n) | O(min(n, alphabet)) |

---

### 3. Longest Substring with K Distinct Characters

**File:** [`src/com.dsa.slidingwindow/LongestSubstringKDistinct.java`](src/com/dsa/slidingwindow/LongestSubstringKDistinct.java)
**LeetCode:** [#340](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/)
**Pattern:** Variable window + HashMap
**Difficulty:** Medium

```
s = "eceba"   k = 2

window grows: e→ec→ece (2 distinct, valid, len=3)
right hits 'b': 3 distinct > k
  shrink: remove 'e' (freq→0, delete key) → "ce" → still 2 distinct
  now window "ceb" has 3 distinct again
  shrink: remove 'c' → "eb"
  continue...
answer: 3
```

| Time | Space |
|------|-------|
| O(n) | O(k) |

---

### 4. Minimum Window Substring

**File:** [`src/com.dsa.slidingwindow/MinWindowSubstring.java`](src/com/dsa/slidingwindow/MinWindowSubstring.java)
**LeetCode:** [#76](https://leetcode.com/problems/minimum-window-substring/)
**Pattern:** Variable window + two HashMaps + `formed` counter
**Difficulty:** Hard

```
s = "ADOBECODEBANC"   t = "ABC"

Expand right until all of t is covered (formed == required)
Then shrink left to minimize while still valid

Key variable:
  formed = count of chars meeting required frequency
  When formed == need.size() → valid window found → try to shrink
```

| Time | Space |
|------|-------|
| O(\|s\| + \|t\|) | O(\|s\| + \|t\|) |

---

### 5. Find All Anagrams in a String

**File:** [`src/com.dsa.slidingwindow/SubstringAnagrams.java`](src/com/dsa/slidingwindow/SubstringAnagrams.java)
**LeetCode:** [#438](https://leetcode.com/problems/find-all-anagrams-in-a-string/)
**Pattern:** Fixed window + int[26] frequency comparison
**Difficulty:** Medium

```
s = "cbaebabacd"   p = "abc"

expected = [a:1, b:1, c:1]

Slide window of size 3:
  "cba" → [a:1,b:1,c:1] == expected ✓ → add index 0
  "bae" → [a:1,b:1,e:1] ≠ expected
  ...
  "bac" → [a:1,b:1,c:1] == expected ✓ → add index 6

answer: [0, 6]
```

| Time | Space |
|------|-------|
| O(n) | O(1) — fixed int[26] |

---

### 6. Longest Repeating Character Replacement

**File:** [`src/com.dsa.slidingwindow/LongestRepeatingCharReplacement.java`](src/com/dsa/slidingwindow/LongestRepeatingCharReplacement.java)
**LeetCode:** [#424](https://leetcode.com/problems/longest-repeating-character-replacement/)
**Pattern:** Variable window + highestFreq tracking
**Difficulty:** Medium

```
s = "AABABBA"   k = 1

Key insight:
  replacements needed = window_size - highest_freq_in_window
  If replacements needed > k → shrink window

"AABA": size=4, highestFreq=3(A), replace=4-3=1 <= k ✓  len=4
"AABAB": size=5, replace=5-3=2 > k → shrink
```

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

### 7. Sliding Window Maximum

**File:** [`src/com.dsa.slidingwindow/MaxSlidingWindow.java`](src/com/dsa/slidingwindow/MaxSlidingWindow.java)
**LeetCode:** [#239](https://leetcode.com/problems/sliding-window-maximum/)
**Pattern:** Fixed window + Monotonic Deque (indices)
**Difficulty:** Hard

```
nums = [1,3,-1,-3,5,3,6,7]   k = 3

Deque stores indices in decreasing order of values:
  right=0: dq=[0]       max=nums[0]=1
  right=1: 3>1 → pop 0, dq=[1]   max=3
  right=2: dq=[1,2]     window=[1,3,-1] max=3 ✓

  right=4: 5>all → pop all, dq=[4]  max=5 ✓

answer: [3,3,5,5,6,7]
```

| Time | Space |
|------|-------|
| O(n) | O(k) |

---

### 8. Minimum Size Subarray Sum

**File:** [`src/com.dsa.slidingwindow/MinSizeSubarraySum.java`](src/com/dsa/slidingwindow/MinSizeSubarraySum.java)
**LeetCode:** [#209](https://leetcode.com/problems/minimum-size-subarray-sum/)
**Pattern:** Variable window (greedy shrink)
**Difficulty:** Medium

```
nums = [2,3,1,2,4,3]   target = 7

right=4: sum=2+3+1+2+4=12 >= 7 → update minLen=5, shrink
  remove 2: sum=10 >= 7 → minLen=4, shrink
  remove 3: sum=7 >= 7 → minLen=3, shrink
  remove 1: sum=6 < 7 → stop

answer: 2 → [4,3]
```

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

## Complexity Summary

| Problem | Type | Time | Space | LeetCode |
|---------|------|------|-------|----------|
| Max Sum Subarray K | Fixed | O(n) | O(1) | — |
| Longest No Repeat | Variable | O(n) | O(n) | #3 |
| K Distinct Chars | Variable | O(n) | O(k) | #340 |
| Min Window Substring | Variable | O(n) | O(n) | #76 |
| Find All Anagrams | Fixed | O(n) | O(1) | #438 |
| Char Replacement | Variable | O(n) | O(1) | #424 |
| Sliding Window Max | Fixed + Deque | O(n) | O(k) | #239 |
| Min Size Subarray | Variable | O(n) | O(1) | #209 |

---

## Signal Phrases

When you see these phrases → reach for sliding window:

```
"maximum / minimum sum subarray of size k"
"longest substring with at most k distinct characters"
"minimum window containing all of t"
"find all anagrams / permutations in s"
"longest substring without repeating characters"
"maximum of each window of size k"
"subarray with sum >= target, find minimum length"
"replace at most k characters, longest uniform substring"
```

If a problem mentions a **contiguous subarray or substring** with a constraint → sliding window is almost always the answer.

---

## Running the Code

Each file has a `main` method with test cases:

```bash
# Compile all
javac -d out src/com.dsa.slidingwindow/*.java

# Run individual classes
java -cp out com.dsa.slidingwindow.MaxSumSubarrayK
java -cp out com.dsa.slidingwindow.LongestSubstringNoRepeat
java -cp out com.dsa.slidingwindow.LongestSubstringKDistinct
java -cp out com.dsa.slidingwindow.MinWindowSubstring
java -cp out com.dsa.slidingwindow.SubstringAnagrams
java -cp out com.dsa.slidingwindow.LongestRepeatingCharReplacement
java -cp out com.dsa.slidingwindow.MaxSlidingWindow
java -cp out com.dsa.slidingwindow.MinSizeSubarraySum
```

---

## Related Patterns

- [Two Pointers](../two-pointers/) — same-direction two pointers IS sliding window
- [Heaps](../heaps/) — `MaxSlidingWindow` with heap (O(n log k)) vs deque (O(n))
- [Binary Search](../binary-search/) — some window problems solvable with binary search on answer

---

*Built while working through coding interview patterns in Java. Problems sourced from LeetCode.*
