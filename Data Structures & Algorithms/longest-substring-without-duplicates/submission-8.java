class Solution {
  	 public int lengthOfLongestSubstring(String s) {
	        if(s.length()==0 && s.length()==1){
	            return s.length(); 
	        }
	        int max = 0; 
	        HashSet<Character> set = new HashSet<>(); 
	        int l = 0 ; int r = 0; 
	        while(r<s.length()){
	           if(set.contains(s.charAt(r))){
	        	   while(set.contains(s.charAt(r))){
		                 set.remove(s.charAt(l)); 
		                 l++; 
		              } 
	           }
	     
	           set.add(s.charAt(r)); 
               r++; 
               max = Math.max(set.size(), max);
	        }
	        return max; 
	    }
}
