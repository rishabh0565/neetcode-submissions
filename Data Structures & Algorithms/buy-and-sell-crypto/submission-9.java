class Solution {
    public int maxProfit(int[] prices) {
         int max = 0 ; 
         int l = 0 ; int r = l+1 ; 
         while(l<r && r<prices.length){
            if(prices[r]>prices[l]){
                max = Math.max(max,prices[r]-prices[l]); 
                r++; 
            }  
            else {
                 l = r; 
                 r++; 
            }
         }
         return max; 
    }
}
