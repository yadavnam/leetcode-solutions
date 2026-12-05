// ==========================================================
// 1624. Largest Substring Between Two Equal Characters
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 6 ms (Beats 29%)
// Memory     : 42.4 MB (Beats 44%)
// Link       : https://leetcode.com/problems/largest-substring-between-two-equal-characters/
// ==========================================================

class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int lo = 0;
        int hi = 0;
        int maxlen = -1;

        while(lo<s.length()){
            hi = lo+1;
            while(hi<s.length()){
                if(s.charAt(lo) == s.charAt(hi)){
                    maxlen = Math.max(maxlen , hi-lo-1);
                }
                hi++;
            }
            lo++;
        }
        return maxlen;
    }
}