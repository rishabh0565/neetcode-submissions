class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();  
        Arrays.sort(nums);    //O(nlogn)
        for(int i = 0 ; i < nums.length-2 ; i++){
            if(nums[i] > 0 ) break; 
             if(i>0 && nums[i] == nums[i-1]) continue; 
             int first = nums[i]; 
             int l =  i +1 ; 
             int r = nums.length -1 ;
             while(l<r){
               
                if(nums[l] + nums[r] + first < 0){
                     l++; 
                }
                else if (nums[l] + nums[r] + first > 0 ){
                    r--; 
                }
                else { 
                     ArrayList<Integer> arr = new ArrayList<>(); 
                     arr.add(first) ; 
                     arr.add(nums[l]); 
                     arr.add(nums[r]); 
                     res.add(arr); 
                     l++ ; r--; 
                     while(l<r && nums[l] == nums[l-1]){
                         l++; 
                     }
                }
             }
        }
        return res;
    }
}
