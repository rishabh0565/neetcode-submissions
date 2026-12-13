class Solution {
public int trap(int[] height) {
	        int [] maxPrefix  =  new int[height.length]; 
	        int [] maxPostfix  =  new int[height.length]; 
	        int res = 0; 
	        for(int i = 0 ; i < height.length ; i++){
	        	if(i==0) {
	        		maxPrefix[i] = height[i]; 
	        	}
	        	else {
	            maxPrefix[i] = Math.max(maxPrefix[i-1], height[i]); 
	        	}}
	         for(int i = height.length-1 ; i>=0 ; i--){
	       if(i==height.length-1)
	    	   maxPostfix[i] = height[i]; 
	        	 else
	        	 maxPostfix[i] = Math.max(maxPostfix[i+1], height[i]); 
	        }

	        for(int i = 0 ; i < height.length ; i++){
	          res+=  Math.min (maxPrefix[i], maxPostfix[i]) - height[i] ;  
	        }
	        return res; 
	    }
}
