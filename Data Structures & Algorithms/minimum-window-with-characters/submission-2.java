class Solution {
   	 public String minWindow(String s, String t) {
		    if(s.length() < t.length()) {
		    	return ""; 
		    }
	        HashMap<Character, Integer> needMap = new HashMap<>(); 
	        HashMap<Character , Integer> haveMap = new HashMap<>(); 
	        for(char c : t.toCharArray()){
	             needMap.put(c, needMap.getOrDefault(c, 0 ) + 1); 
	        }
	        int[] res = new int[]{0,0};   int size = Integer.MAX_VALUE ; 
	        int l = 0 ; int have  = 0 ; int need = needMap.size(); 
	        for(int r = 0 ; r<s.length() ; r++){
	              if(needMap.containsKey(s.charAt(r))){
	            	  haveMap.put(s.charAt(r), haveMap.getOrDefault(s.charAt(r), 0) + 1);
	            	  if(haveMap.containsKey(s.charAt(r))) {
		                	 if(needMap.get(s.charAt(r)) ==haveMap.get(s.charAt(r))){
		                		 have++; 
		                	 }
		                 }
	                      // now increment l after adding result 
	                     while(have==need ){
	                                if(size > r-l+1){
	                                res[0] = l ; 
	                                 res[1] = r ;
	                                 size =  r-l+1; 
	                               }
	                          if(needMap.containsKey(s.charAt(l))){
	                        	  haveMap.put(s.charAt(l), haveMap.get(s.charAt(l)) -1 ); 
	                        	  if(haveMap.get(s.charAt(l)) < needMap.get(s.charAt(l))) {
	                        		  have--;
	                        	  }           
	                          } l++;
	                     }
	                  }
	              }
	        

	        return  size==Integer.MAX_VALUE ? "" :  s.substring(res[0], res[1]+1); 
	    }

}
