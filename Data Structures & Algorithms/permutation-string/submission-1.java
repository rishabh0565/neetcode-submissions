class Solution {
   public boolean checkInclusion(String s1, String s2) {
		if(s1.length() > s2.length()) return false;
        HashMap<Character , Integer > freqs = new HashMap<>(); 
        HashMap<Character, Integer> freqss = new HashMap<>(); 
        for(char c : s1.toCharArray()){
            freqs.put(c , freqs.getOrDefault(c,0) + 1); 
        }
          
        int l =  0 ; int r = s1.length()-1; 
        while(r<s2.length()){
        	String sub = s2.substring(l,r+1);
           for(char ch : sub.toCharArray() ){
            freqss.put(ch , freqss.getOrDefault(ch,0) + 1); 
             }  
           int count = 0 ; 
             for(Map.Entry<Character, Integer> entry : freqss.entrySet()){
                  int value  = entry.getValue(); 
                  char c = entry.getKey();
                  if(freqs.containsKey(c) && freqs.get(c) == value){
                    count++; 
                  } 
             }
             if(count == freqs.size())
            	 return true; 
             freqss.clear(); 
             l++; r++; 
        }
        return false; 
       
    }
}
