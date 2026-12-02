// ==========================================================
// 128. Longest Consecutive Sequence
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 31 ms (Beats 71%)
// Memory     : 95.5 MB (Beats 24%)
// Link       : https://leetcode.com/problems/longest-consecutive-sequence/
// ==========================================================

class Solution {
    public int longestConsecutive(int[] nums) {
        Set <Integer> st = new HashSet<>();
        int lar =0;
        for(int num:nums){
            st.add(num);
        }
        for(int it:st){
            if(!st.contains(it-1)){
                int cnt = 1;
                int x = it;

                while(st.contains(x+1)){
                    x++;
                    cnt++;
                }
                lar = Math.max(lar , cnt);
            }
        }
        return lar;
    }
}