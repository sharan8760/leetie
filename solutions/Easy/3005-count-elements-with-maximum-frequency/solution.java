// ──────────────────────────────────────────────────
// Problem  : 3005. Count Elements With Maximum Frequency
// Difficulty: Easy
// Tags     : Array, Hash Table, Counting
// Link     : https://leetcode.com/problems/count-elements-with-maximum-frequency/
// Runtime  : 1 ms (beats 100%)
// Memory   : 43360000 (beats 87%)
// Language : java
// Copyright: (c) 2026 sharan8760. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] freq = new int[101];
        int maxFreq = 0;

        for (int num : nums) {
            freq[num]++;
            if (freq[num] > maxFreq) {
                maxFreq = freq[num];
            }
        }

        int total = 0;
        for (int count : freq) {
            if (count == maxFreq) {
                total += count;
            }
        }

        return total;
    }
}