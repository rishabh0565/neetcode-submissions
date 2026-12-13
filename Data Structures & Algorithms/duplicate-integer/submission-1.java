class Solution {
   public boolean hasDuplicate(int[] nums) {
		   HashSet<Integer> set = new HashSet<>(); 
		   for(int a : nums) {
			    if(set.contains(a)) {
			    	return true;
			    }
                set.add(a);
			    
		   }
		   return false; 
	    }
}
