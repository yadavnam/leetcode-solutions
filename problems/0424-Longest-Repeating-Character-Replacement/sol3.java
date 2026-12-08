// ==========================================================
// 424. Longest Repeating Character Replacement
// Difficulty : Medium
// Language   : Java
// Solution   : #3
// Runtime    : 7 ms (Beats 93%)
// Memory     : 45.7 MB (Beats 71%)
// Link       : https://leetcode.com/problems/longest-repeating-character-replacement/
// ==========================================================

class Solution {
    public int characterReplacement(String s, int k) {
        int lo = 0;
        int hi = 0;
        int freq[] = new int[26];
        int maxfreq = 0;
        int maxlen = 0;

        while (hi < s.length()) {
            char ch = s.charAt(hi);
            freq[ch - 'A']++;
            maxfreq = Math.max(maxfreq, freq[ch - 'A']);

            while (hi - lo + 1 - maxfreq > k) {
                freq[s.charAt(lo) - 'A']--;
                lo++;
            }
            maxlen = Math.max(maxlen, hi - lo + 1);
            hi++;
        }
        return maxlen;
    }
}