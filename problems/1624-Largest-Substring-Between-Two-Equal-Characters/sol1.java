// ==========================================================
// 1624. Largest Substring Between Two Equal Characters
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 31%)
// Memory     : 42.1 MB (Beats 70%)
// Link       : https://leetcode.com/problems/largest-substring-between-two-equal-characters/
// ==========================================================

class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int n = s.length();
        int maxlen = -1;
        for(int i=0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(s.charAt(i) == s.charAt(j)){
                    maxlen = Math.max(maxlen , j-i-1);
                }
            }
        }
        return maxlen;
    }
}