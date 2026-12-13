class Solution {
    public int findMin(int[] nums) {
        int l = 0 ; int r = nums.length-1; 
        int min = Integer.MAX_VALUE;
        while(l<=r){

              if(nums[l] < nums[r]){
                min = Math.min(min, nums[l]); 
                break; 
              }
              // find which portion we are in 
              int mid = l+(r-l)/2; 
              int midNum = nums[mid];
                min = Math.min(min, midNum);  
             // this is the left side of array 
              if(midNum>=nums[l]){
                  l = mid +1; 
              }

               else {
                r = mid-1; 
             }
              // this is right side 
             
            
        }
        return min; 
    }
}
