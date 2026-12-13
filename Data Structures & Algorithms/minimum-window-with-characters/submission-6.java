class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> needMap = new HashMap<>(); 
        HashMap<Character, Integer> haveMap = new HashMap<>(); 
        for(int i = 0 ; i< t.length() ; i++){
             needMap.put(t.charAt(i) , needMap.getOrDefault(t.charAt(i),0)+1); 
        }
        int need = needMap.size(); 
        int have = 0; 
        int l = 0 ; 
        int min = Integer.MAX_VALUE;
        int [] res = new int[2]; 
        for(int r = 0 ; r<s.length() ; r++) {
             char c = s.charAt(r); 
             if(needMap.containsKey(c)){
                haveMap.put(c , haveMap.getOrDefault(c,0)+1); 
                if(haveMap.get(c) == needMap.get(c)){
                     have++; 
                }
             }

                while(l<=r && have == need){
                    if (have == need && min > r - l + 1) {
					min = r - l + 1;
					res[0] = l;
					res[1] = r;
				}
                    char removeC = s.charAt(l); 
                     if(haveMap.containsKey(removeC)){
                         haveMap.put(removeC, haveMap.getOrDefault(removeC, 0) - 1); 
                         if(haveMap.get(removeC)<needMap.get(removeC)){
                               have--; 
                         }
                     }
                     
                     l++; 
                }
                 
             
          
        }
           return (min == Integer.MAX_VALUE) ? "" : s.substring(res[0], res[1]+1); 
    }
}
