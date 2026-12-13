class Solution {
    public int maxProfit(int[] prices) {
        int l = 0 ;
       int r = l+1 ;
       int max = 0 ;  
       while(r<prices.length){
          if(prices[r] < prices[l] ){
             l = r; 
             r+=1; 
          }
          else{
           max=   Math.max(max, prices[r] - prices[l]);
           r+=1;
          }
       }
       return max; 
    }
}
