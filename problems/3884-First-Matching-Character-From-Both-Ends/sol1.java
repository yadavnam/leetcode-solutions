// ==========================================================
// 3884. First Matching Character From Both Ends
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 82%)
// Memory     : 43 MB (Beats 48%)
// Link       : https://leetcode.com/problems/first-matching-character-from-both-ends/
// ==========================================================

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n-i-1)) {
                return i;
            }
        }
        return -1;
    }
}