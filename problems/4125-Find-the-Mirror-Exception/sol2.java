// ==========================================================
// 4125. Find the Mirror Exception
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 8 ms (Beats 6%)
// Memory     : 46.6 MB (Beats 7%)
// Link       : https://leetcode.com/problems/find-the-mirror-exception/
// ==========================================================

class Solution {
    public int findMirrorException(int[] nums) {
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            int rev = reverse(nums[i]);
            if(!contains(nums , rev)) return nums[i];
       }
       return -1;
    }
    boolean contains(int[] nums , int target ){
        int lo = 0;
        int hi = nums.length-1;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(nums[mid] == target) return true;
            if(nums[mid]<target) lo = mid+1;
            else hi = mid-1;
        }
        return false;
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