
# Longest Substring Without Repeating Characters

## Problem
Given a string, find the length of the longest substring
that contains no repeating characters.

## Approach
HashMap + Sliding Window

### Explanation
- Use a HashMap to store each character and its latest index.
- Use two pointers, left and right, to maintain a sliding window.
- When a repeating character is found inside the current window,
  move left past its previous occurrence.
- Update the character's latest index in the HashMap.
- Track the maximum window length.

## Complexity Analysis

- Time Complexity: O(n)
- Space Complexity: O(min(n, character set size))

## Example

Input: "abcabcbb"

Output: 3

Explanation: "abc" is the longest substring without repeating characters.
