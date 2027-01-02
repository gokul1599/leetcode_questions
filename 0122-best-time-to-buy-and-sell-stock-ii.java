// 122. Best Time to Buy and Sell Stock II (Medium)
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
// Language: Java | Accepted: Jan 01, 2027 12:05

class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int profit=0;
        for(int i=1;i<n;i++){
            if(prices[i]>prices[i-1]){
                profit+=-prices[i-1]+prices[i];
            }
        }
        return profit;
    }
}