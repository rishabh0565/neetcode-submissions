class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE; 
        for(int i = 0 ; i< piles.length ; i++){
            if(max < piles[i]){
                 max = piles[i]; 
            }
        }
     int res = max;
     int l = 1 ; int r = max;
       while(l<=r){
         int k = l+(r-l)/2; 
         int sum = 0 ; 
         for(int i = 0 ; i < piles.length ; i++){
           sum+= (int) Math.ceil((double)( (double)piles[i]/ (double) k));
       }
       if(sum<=h){
          res =  Math.min(k , res);
          r=k-1; 
       }
       else if (sum>h){
        l= k+1; 
       }
       }

       return res; 

       
    }
}
