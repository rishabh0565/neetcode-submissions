class Solution {
   public int minEatingSpeed(int[] piles, int h) {
		 int l = 1; 
         int r = Arrays.stream(piles).max().getAsInt();
		   int res = r; 
		      while (l<=r){
		         int mid = l+(r-l)/2; 
		         int k = mid; 
		          int sum  = 0 ; 
		         for(int i = 0 ; i<piles.length ; i++) { 
		             sum += (int) Math.ceil((double)piles[i]/k);
		         }
		        if(sum > h){
		            l = k+1;  
		        }
		        else if (sum <= h){
		            res =  Math.min(res,k); 
		             r =k -1  ; 
		        }
		      }
		      return res; 		      	        
		    }
}
