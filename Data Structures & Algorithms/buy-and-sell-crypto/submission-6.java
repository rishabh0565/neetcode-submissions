class Solution {
    public int maxProfit(int[] prices) {
        int max = 0; 
        int l = 0 ; int r=1;  
        while(r<prices.length){
            if(prices[l]>prices[r]){
                 l=r; 
            } 
            max = Math.max(prices[r]-prices[l],max); 
            r++; 
        }
        return max; 
    }
}
