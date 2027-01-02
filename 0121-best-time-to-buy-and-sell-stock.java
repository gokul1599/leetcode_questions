// 121. Best Time to Buy and Sell Stock (Easy)
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
// Language: Java | Accepted: Jan 01, 2027 11:56

class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int minprice=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int i=0;i<n;i++){
            if(prices[i]<minprice){
                minprice=prices[i];
            }
            else if (prices[i]-minprice > maxprofit){
                maxprofit=prices[i]-minprice;
            }
        }
        return maxprofit;
    }
}