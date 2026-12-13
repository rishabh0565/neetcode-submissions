class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set  = new HashSet<>(); 
        for(int ele : nums){
             set.add(ele); 
        }
        int max = 0 ; 
        for(int num : nums){
             if(!set.contains(num-1)){
                int count = 1; 
                 while(set.contains(num+1)){
                    count++; 
                    num+=1; 
                 } 
                 max = Math.max(max,count); 
             }
        }

        return max;
    }
}
