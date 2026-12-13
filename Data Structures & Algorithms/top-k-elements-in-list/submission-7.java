class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] values = new ArrayList[nums.length+1]; 
        for(int i = 0 ; i< values.length ; i++){
               values[i] = new ArrayList<>(); 
        }
         HashMap<Integer,Integer> map = new HashMap<>(); 
         for(int i = 0 ; i<nums.length ; i++){
              map.put(nums[i], map.getOrDefault(nums[i],0)+1); 
         }
         for(Map.Entry<Integer,Integer> entry : map.entrySet()){
             int key = entry.getKey(); 
             int value = entry.getValue(); 
             values[value].add(key); 
         }
         int res [] = new int[k];
         int count = 0 ; 
         int idx = values.length-1; 
         while(count < k){
            List<Integer> l = values[idx--]; 
           for (int i : l){
                if(count<k){
                    res[count++] = i;  
                }
                else{
                    return res;
                }
           }
         }
         return res;  
    }
}
