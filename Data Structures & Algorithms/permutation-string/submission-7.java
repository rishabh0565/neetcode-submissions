class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> freq1 = new HashMap<>(); 
        HashMap<Character, Integer> freq2 = new HashMap<>();
        if(s1.length() > s2.length())
           return false; 

        for(char c : s1.toCharArray()){
             freq1.put(c, freq1.getOrDefault(c,0)+1); 
        }

        int l = 0 ; 
        for(int r = s1.length()-1 ; r < s2.length() ; r++,l++){
              String subString = s2.substring(l, r+1); 
            
           for (char c : subString.toCharArray()) {
				freq2.put(c, freq2.getOrDefault(c, 0) + 1);
			}

			if (compare(freq1, freq2))
				return true;
			freq2.clear();
        }
        return false; 
    }

    public boolean compare(HashMap<Character, Integer> freq1 , HashMap<Character, Integer> freq2){
       
        int size = 0 ; 
        for(Map.Entry<Character, Integer> entry : freq2.entrySet()){
             char c = entry.getKey(); 
             int f = entry.getValue(); 
             if(freq1.containsKey(c)) {
                 if(freq1.get(c) == f) size++;  
             }
               
        }
        if(size == freq2.size()){
            return true;
        }
        return false; 
    }
}
