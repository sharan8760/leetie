# ──────────────────────────────────────────────────
# Problem  : 921. Minimum Add to Make Parentheses Valid
# Difficulty: Medium
# Tags     : String, Stack, Greedy, Bracket Sequences
# Link     : https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/
# Runtime  : 1 ms (beats 40%)
# Memory   : 12348000 (beats 48%)
# Language : python
# Copyright: (c) 2026 sharan8760. All rights reserved.
# Synced by: leetie
# ──────────────────────────────────────────────────

class Solution(object):
    def minAddToMakeValid(self, s):
        """
        :type s: str
        :rtype: int
        """
        open_needed = 0
        moves = 0

        for ch in s:
            if ch == "(":
                open_needed += 1
            else:  # ch == ')'
                if open_needed > 0:
                    open_needed -= 1
                else:
                    moves += 1

        return moves + open_needed