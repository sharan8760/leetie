# ──────────────────────────────────────────────────
# Problem  : 881. Boats to Save People
# Difficulty: Medium
# Tags     : Array, Two Pointers, Greedy, Sorting, Timsort
# Link     : https://leetcode.com/problems/boats-to-save-people/
# Runtime  : 73 ms (beats 24%)
# Memory   : 16212000 (beats 86%)
# Language : python
# Copyright: (c) 2026 sharan8760. All rights reserved.
# Synced by: leetie
# ──────────────────────────────────────────────────

class Solution(object):
    def numRescueBoats(self, people, limit):
        people.sort()
        left = 0
        right = len(people) - 1
        boats = 0

        while left <= right:
            if people[left] + people[right] <= limit:
                left += 1
            right -= 1
            boats += 1

        return boats