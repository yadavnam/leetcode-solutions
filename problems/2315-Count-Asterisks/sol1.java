// ==========================================================
// 2315. Count Asterisks
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 50%)
// Memory     : 42.2 MB (Beats 92%)
// Link       : https://leetcode.com/problems/count-asterisks/
// ==========================================================

class Solution {
    public int countAsterisks(String s) {
        int star = 0;
        int bar = 0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '|')bar++;
            if(s.charAt(i) == '*' && bar%2 ==0){
                star++;
            }
        }
        return star;
    }
}