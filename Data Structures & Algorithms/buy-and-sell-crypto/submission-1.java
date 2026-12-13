class Solution {
    public int maxProfit(int[] prices) {
         int l = 0 ; int r = l+1 ; 
         int res = 0; 
         while (r < prices.length){
              if(prices[l] > prices[r]){
                   l = r; 
              }
              else if (prices[l] < prices[r]){
                 res =  Math.max(prices[r] - prices[l], res); 
              }
              r+=1; 
         }
         return res; 
    }
}
