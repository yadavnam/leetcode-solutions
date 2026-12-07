// ==========================================================
// 1021. Remove Outermost Parentheses
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 4 ms (Beats 53%)
// Memory     : 42.9 MB (Beats 94%)
// Link       : https://leetcode.com/problems/remove-outermost-parentheses/
// ==========================================================

class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder str = new StringBuilder();
        int cnt = 0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '('){
                if(cnt!=0){
                    str.append(s.charAt(i));
                }
                cnt++;
            }else{
                cnt--;
                if(cnt!=0){
                    str.append(s.charAt(i));
                }
            }
        }
        return str.toString();
    }
}