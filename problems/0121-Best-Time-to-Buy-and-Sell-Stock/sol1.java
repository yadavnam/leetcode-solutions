// ==========================================================
// 121. Best Time to Buy and Sell Stock
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 51%)
// Memory     : 94.2 MB (Beats 32%)
// Link       : https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
// ==========================================================

class Solution {
    public int maxProfit(int[] prices) {
        int maxpro = 0;
        int lo = 0;
        int hi = 1;

        while(hi<prices.length){
            if(prices[lo]<prices[hi]){
                int profit = prices[hi] - prices[lo];
                maxpro = Math.max(maxpro , profit);
            }
            else{
                lo = hi;
            }
            hi++;
        }
        return maxpro;
    }
}