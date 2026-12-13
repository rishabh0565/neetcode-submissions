class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int max = 0 ;  
        for(int i = 0 ; i < nums.length ; i++){
            set.add(nums[i]);
        }
        for(int i = 0 ; i < nums.length ; i++){
            int number = nums[i]; 
             if(!set.contains(number-1)){
                 int count = 0;  
                 while(set.contains(number++)){
                     count++;
                 }  
                max = Math.max(count, max); 
             }
        }
        return max ; 
    }
}
