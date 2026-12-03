// ==========================================================
// 424. Longest Repeating Character Replacement
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 8 ms (Beats 75%)
// Memory     : 45.7 MB (Beats 75%)
// Link       : https://leetcode.com/problems/longest-repeating-character-replacement/
// ==========================================================

class Solution {
    public int characterReplacement(String s, int k) {
        int lo = 0;
        int hi = 0;
        int maxfreq = 0;
        int maxlen = 0;

        int freq[] = new int[26];

        while(hi<s.length()){
            freq[s.charAt(hi)-'A']++;
            maxfreq = Math.max(maxfreq , freq[s.charAt(hi)-'A']);

            while(hi-lo+1-maxfreq >k){
                freq[s.charAt(lo)-'A']--;
                lo++;
            }
            maxlen = Math.max(maxlen , hi-lo+1);
            hi++;
        }
        return maxlen;
    }
}