// ==========================================================
// 1614. Maximum Nesting Depth of the Parentheses
// Difficulty : Easy
// Language   : Java
// Solution   : #4
// Runtime    : 0 ms (Beats 100%)
// Memory     : 41.8 MB (Beats 98%)
// Link       : https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
// ==========================================================

class Solution {
    public int maxDepth(String s) {
        int cnt  = 0;
        int maxcnt = 0;

        for(char ch:s.toCharArray()){
            if(ch == '('){
                cnt++;
                maxcnt = Math.max(cnt , maxcnt);
            }
            else if(ch == ')'){
                cnt--;
            }
        }
        return maxcnt;
    }
}