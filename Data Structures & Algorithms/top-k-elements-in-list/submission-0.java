class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    ArrayList<Integer>[] res = new ArrayList[nums.length];
	        HashMap<Integer, Integer> map = new HashMap<>(); 
	        for(int i = 0 ; i<nums.length ; i++){
		         res[i] = new ArrayList<Integer>();
		       } 
	       for(int i = 0 ; i<nums.length ; i++){
	          map.put(nums[i],  map.getOrDefault(nums[i], 0)  + 1); 
	       } 
	       for(Map.Entry<Integer,Integer> entry : map.entrySet()){
	           res[entry.getValue()-1].add(entry.getKey());  
	       }
	        int [] ans = new int[k];
	       for(int j = nums.length-1 ,  m = 0  ; j>=0 &&  m<=k; j-- ){
	             for( int a : res[j]){
	                  if(m+1>k){
	                    break; 
	                  }
	                  ans[m] = a; 
	                  m++; 
	             }  
	       }
	       return ans;
	       
	    }
}
