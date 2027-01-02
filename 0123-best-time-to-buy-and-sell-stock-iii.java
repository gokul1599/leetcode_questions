// 123. Best Time to Buy and Sell Stock III (Hard)
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
// Language: Java | Accepted: Jan 01, 2027 12:27

class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int buy1=Integer.MAX_VALUE;
        int profit1=0;
        int profit2=0;
        int buy2=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int price=prices[i];
            if(price<buy1){
                buy1=price;
            }
            if(price-buy1 > profit1){
                profit1= price-buy1;
            }
            if(price-profit1 < buy2){
                buy2=price-profit1;
            }
            if(price-buy2 > profit2){
                profit2=price-buy2;
            }
        }
        return profit2;
    }
}