// ==========================================================
// 15. 3Sum
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 35 ms (Beats 51%)
// Memory     : 58.7 MB (Beats 69%)
// Link       : https://leetcode.com/problems/3sum/
// ==========================================================

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> l1 = new ArrayList<>();
        int n = nums.length;

        for(int i=0;i<n-2;i++){
            if( i > 0  && nums[i] == nums[i-1]) continue;

            int j = i+1;
            int k = n-1;

            while(j<k){
                int sum = nums[i] + nums[k] + nums[j];
                if( sum == 0){
                    l1.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    while( j<k && nums[j]==nums[j-1])j++;
                    while( j<k && nums[k]==nums[k+1])k--;
                }
                else if(sum<0){
                    j++;
                }
                else{
                    k--;
                }
            }
        }
        return l1;
    }
}