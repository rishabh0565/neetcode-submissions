class Solution {
     public int search(int[] nums, int target) {
	      int l = 0; int r = nums.length-1; 
          while(l<=r){
              int mid = l+(r-l)/2; 

                if(target == nums[mid]){
                     return mid; 
                }

              // i am in left sorted array
              if(nums[mid] >= nums[l]){
                 if(target>nums[mid] || target<nums[l]){
                    l = mid + 1; 
                 }   
                 else{
                    r = mid-1; 
                 }
              }
              // i am in right sorted array. 
              else{
                    if(target> nums[r] || target < nums[mid]){
                         r = mid -1; 
                    }
                    else{
                        l = mid +1 ; 
                    }
              }
          } return -1; 
    }
}