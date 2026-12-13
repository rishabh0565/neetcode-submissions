class Solution {
	  public int[] productExceptSelf(int[] nums) {
	        int[] prefix = new int[nums.length]; 
	       int[] postfix = new int[nums.length]; 
	       int [] res = new int[nums.length]; 
	       for(int i = 0; i< nums.length ; i++){
	           if(i==0){
	            prefix[i] = nums[0]; 
	           }
	           else{
	             prefix[i] = prefix[i-1]*nums[i];
	           }
	       }
	       for(int j = nums.length -1 ; j>=0 ; j--){
	        if(j == nums.length-1){
	            postfix[j] = nums[j];
	        }
	        else{
	            postfix[j]=postfix[j+1]*nums[j]; 
	        }
	       }
	       for(int k = 0 ; k<nums.length ; k++){
	          if(k==0){
	            res[k] = 1*postfix[k+1]; 
	          }
	          else if(k==nums.length-1){
	            res[k] = 1*prefix[k-1]; 
	          }
	          else{
	            res[k] = prefix[k-1] * postfix[k+1]; 
	           }
	       }
	       return res; 
	    }
}  
