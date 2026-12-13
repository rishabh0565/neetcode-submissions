class Solution {
    public int minEatingSpeed(int[] piles, int h) {
	        int maxNo = 0; 
	        
	        for(int i : piles){
	             if(maxNo<i) maxNo = i; 
	        }
	        int ans = maxNo; 
	        int l = 1 ; int r = maxNo;
	        while(l<=r){
	            int mid = l+(r-l)/2;
	              int time = 0; 
	             for(int pile : piles){
	                 time+= (int) Math.ceil(((double)pile/(double)mid)); 
	             }
	             if(time>h){
	                 l = mid+1; 
	             }
	             if(time<=h){
	                ans = Math.min(ans,mid); 
	                 r= mid-1;                  
	             }
	        }
	        return ans; 
	    }
}
