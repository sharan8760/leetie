// ──────────────────────────────────────────────────
// Problem  : 1394. Find Lucky Integer in an Array
// Difficulty: Easy
// Tags     : Array, Hash Table, Counting
// Link     : https://leetcode.com/problems/find-lucky-integer-in-an-array/
// Runtime  : 2 ms (beats 81%)
// Memory   : 44680000 (beats 65%)
// Language : java
// Copyright: (c) 2026 sharan8760. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int findLucky(int[] arr) {
        int[] freq = new int[501];

        for (int num : arr) {
            freq[num]++;
        }

        for (int i = 500; i >= 1; i--) {
            if (freq[i] == i) {
                return i;
            }
        }

        return -1;
    }
}