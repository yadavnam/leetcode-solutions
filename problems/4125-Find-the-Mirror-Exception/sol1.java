// ==========================================================
// 4125. Find the Mirror Exception
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 100%)
// Memory     : 45.8 MB (Beats 90%)
// Link       : https://leetcode.com/problems/find-the-mirror-exception/
// ==========================================================

class Solution {
    public int findMirrorException(int[] nums) {
        for(int i=0;i<nums.length;i++){
            boolean found = false;
            int rev = reverse(nums[i]);
            for(int j=0;j<nums.length;j++){
                if(nums[j] == rev){
                    found = true;
                    break;
                }
            }
            if(!found) return nums[i];
        }
        return -1;
    }
    int reverse( int x ){
        int rev = 0;
        while( x>0){
            int digit = x%10;
            rev = rev*10+digit;
            x = x/10;
        }
        return rev;
    }
}