class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] suffix = new int[nums.length];
        int [] postfix = new int[nums.length];
        int [] result = new int[nums.length];
        for(int i = 0 ; i<nums.length ; i++){
            if(i==0)
            suffix[i] = nums[i];
            else
            suffix[i]  = suffix[i-1]* nums[i];
        } 
        for(int i = nums.length-1 ; i>=0 ; i--){
            if(i==nums.length-1)
            postfix[i] = nums[i];
            else
            postfix[i]  = postfix[i+1]* nums[i];
        } 

        for(int i = 0 ; i<nums.length ; i++){
            if(i==0)
            result[i] = postfix[i+1];
            else if(i==nums.length-1)
            result[i] = suffix[i-1];
            else
            result[i]  = suffix[i-1]* postfix[i+1];
        } 
        return result;
    }
}  
