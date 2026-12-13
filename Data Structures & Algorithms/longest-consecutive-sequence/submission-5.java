class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>(); 
        for(int ele : nums){
              set.add(ele); 
        }
        int max = 0; 

        for(int ele: nums){
              if(!set.contains(ele-1)){
                int count = 1 ; 
                while(set.contains(ele+1)){
                     count++; 
                     ele+=1;
                } 
              max =  Math.max(max,count); 
              }
        }
        return max; 
    }
}
