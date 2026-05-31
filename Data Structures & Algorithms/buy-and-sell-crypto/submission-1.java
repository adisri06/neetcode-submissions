class Solution {
    public int maxProfit(int[] prices) {
     int min_prices = prices[0];
     int max_profit =0;
     for(int i =1;i< prices.length;i++){
       int profit = prices[i] - min_prices;
        max_profit = Math.max(profit,max_profit);
         min_prices = Math.min(min_prices, prices[i]);

     }
    return max_profit;
    }
}
