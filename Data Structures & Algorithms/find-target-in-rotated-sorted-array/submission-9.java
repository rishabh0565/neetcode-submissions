class Solution {
    public int search(int[] nums, int target) {
        int l = 0 ; int r = nums.length-1; 

        while(l<=r){
             int mid = l+(r-l)/2 ; 
             int midNumber = nums[mid]; 

             if(midNumber == target) return mid; 
             if(midNumber>=nums[l]){
                  if(midNumber>target && target>=nums[l]){
                     r = mid-1; 
                  }
                  else {
                     l = mid+1; 
                  }
             }
            else {
                if (nums[mid] < target && target <= nums[r]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        } 
             return -1; 
            
        }
    }

