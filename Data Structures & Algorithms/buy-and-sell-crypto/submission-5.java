class Solution {
    public int maxProfit(int[] prices) {
        int r = 1 ; int l = 0;  
        int max = 0 ; 
        while(l<r && r<prices.length){
             int val = prices[r] - prices[l]; 
                if(val>0)
            max =  Math.max(max, val); 
             if(prices[l] > prices[r]){
                 l = r ;
             }
             r++; 
          
        }
        return max; 
    }
}
