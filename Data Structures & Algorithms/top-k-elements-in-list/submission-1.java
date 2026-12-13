class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        ArrayList<Integer>[] arr = new ArrayList[nums.length+1];
        HashMap<Integer, Integer> freq   = new HashMap<>() ;

        for(int i = 0 ; i<arr.length ; i++){
             arr[i] = new ArrayList<>(); 
        }
        for(int a : nums){
             freq.put(a, freq.getOrDefault(a,0)+1);
        }
        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            arr[entry.getValue()].add(entry.getKey()); 
        }
        int [] res = new int[k]; int pos = 0 ;
       for(int  i = arr.length-1 ; (i > 0 && pos<k) ; i--){ 
            for(int a :arr[i]){
                  res[pos++] = a; 
                  if(pos ==k){
                     return res; 
                  }
            }
       }
       return res; 
    }
}
