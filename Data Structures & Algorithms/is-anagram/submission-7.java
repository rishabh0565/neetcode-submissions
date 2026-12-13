class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> freq1 = new HashMap<>();
          HashMap<Character, Integer> freq2 = new HashMap<>();
           for(char c : s.toCharArray()) {
        	    freq1.put(c, freq1.getOrDefault(c , 0)+1); 
           }
           for(char c : t.toCharArray()) {
       	    freq2.put(c, freq2.getOrDefault(c , 0)+1); 
          }
           if(freq1.size() !=freq2.size()) {
        	    return false;
           }
           for(Map.Entry<Character, Integer> entry : freq1.entrySet())
           { 
        	   char c = entry.getKey(); 
        	   int val = entry.getValue(); 
        	   if(!freq2.containsKey(c))
        		   return false;
        	   else {
        		    if (freq2.get(c) != val) {
        		    	return false;
        		    }
        	   }
           }
        	   return true; 
   
  
    }
}
