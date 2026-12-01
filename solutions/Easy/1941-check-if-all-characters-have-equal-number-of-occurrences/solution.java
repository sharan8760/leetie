// ──────────────────────────────────────────────────
// Problem  : 1941. Check if All Characters Have Equal Number of Occurrences
// Difficulty: Easy
// Tags     : Hash Table, String, Counting
// Link     : https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/
// Runtime  : 2 ms (beats 84%)
// Memory   : 42668000 (beats 81%)
// Language : java
// Copyright: (c) 2026 sharan8760. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int target = 0;
        for (int count : freq) {
            if (count > 0) {
                if (target == 0) {
                    target = count;
                } else if (count != target) {
                    return false;
                }
            }
        }

        return true;
    }
}
  