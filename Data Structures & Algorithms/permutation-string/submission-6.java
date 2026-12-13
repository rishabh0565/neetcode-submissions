class Solution {
    public boolean checkInclusion(String s1, String s2) {
	       HashMap<Character,Integer> map1 = new HashMap<>(); 
	      
	        if(s1.length() > s2.length()){
	             return false; 
	        }
	        // first string freq map 
	       for(char c : s1.toCharArray()){
	           map1.put(c, map1.getOrDefault(c,0) +1); 
	       }

	       // second string we will check each time the combination by 
	       // fixed sliding window 

	       int l = 0; int fl = s1.length(); 
	       for(int r = fl-1; r<s2.length() ; r++,l++){
	          String subString = s2.substring(l, r+1); 
	          HashMap<Character,Integer> map2 = new HashMap<>(); 
	           for(char c : subString.toCharArray()){
	           map2.put(c, map2.getOrDefault(c,0) +1); 
	          }
	          int  count = 0 ;
	          for( Map.Entry<Character, Integer> entry : map1.entrySet()){
	              char ch = entry.getKey(); 
	              int f = entry.getValue(); 
	              
	              if(map2.containsKey(ch) && map2.get(ch)==f){
	                 count++;  
	              }

	          }
	          if(map1.size() == count){
	        	   return true; 
	          }
	       }
	       return false; 


	    }

}
