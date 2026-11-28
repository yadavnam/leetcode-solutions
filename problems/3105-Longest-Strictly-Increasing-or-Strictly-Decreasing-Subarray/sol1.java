// ==========================================================
// 3105. Longest Strictly Increasing or Strictly Decreasing Subarray
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 43.9 MB (Beats 50%)
// Link       : https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/
// ==========================================================

class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int up = 1;
        int down = 1;
        int maxlen = 1;
    
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]<nums[i]){
                up++;
                down = 1;
            }
            else if(nums[i-1]>nums[i]){
                down++;
                up = 1;
            }
            else{
                up = 1;
                down =1;
            }
            maxlen = Math.max(maxlen, Math.max(up, down));
        }
        return maxlen;
    }
}