class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>(); 
        int max = 0; 
        for(int ele : nums){
             set.add(ele); 
        }

        for(int i : nums){
             if(!set.contains(i-1)){
                  int number = i; 
                  int count = 0 ; 
                 while(set.contains(number)){
                     count++; 
                     number+=1; 
                 }
                 max = Math.max(max , count); 
             }
        }
        return max; 
    }
}
