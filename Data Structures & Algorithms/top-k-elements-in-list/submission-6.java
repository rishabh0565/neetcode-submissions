class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] bus = new ArrayList[nums.length + 1];
        for(int i = 0 ; i< nums.length+1; i++){
              bus[i] = new ArrayList<>(); 
        }
        HashMap<Integer,Integer> map = new HashMap<>(); 
        for(int ele : nums){
              map.put(ele , map.getOrDefault(ele,0)+1); 
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()){
              int key = entry.getKey(); 
              int value = entry.getValue(); 
              bus[value].add(key);           
        }
        int[] result = new int[k]; 
        int count = 0; 
        for(int j = bus.length-1; j>=1; j-- ){
              if(!bus[j].isEmpty() && count<k){
                  for(int ele : bus[j]){
                      if (count<k) 
                      result[count++] = ele; 
                      else
                       return result; 
                  }
              }
        }
        return result;
    }
}
