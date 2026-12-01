// ──────────────────────────────────────────────────
// Problem  : 451. Sort Characters By Frequency
// Difficulty: Medium
// Tags     : Hash Table, String, Sorting, Heap (Priority Queue), Bucket Sort, Counting
// Link     : https://leetcode.com/problems/sort-characters-by-frequency/
// Runtime  : 5 ms (beats 96%)
// Memory   : 46144000 (beats 63%)
// Language : java
// Copyright: (c) 2026 sharan8760. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];
        for (char c : s.toCharArray()) freq[c]++;

        List<Character> list = new ArrayList<>();
        for (int i = 0; i < 128; i++) {
            if (freq[i] > 0) list.add((char) i);
        }

        list.sort((a, b) -> freq[b] - freq[a]);

        StringBuilder sb = new StringBuilder();
        for (char c : list) {
            sb.append(String.valueOf(c).repeat(freq[c]));
        }
        return sb.toString();
    }
}