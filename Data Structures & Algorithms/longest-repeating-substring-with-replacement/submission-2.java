class Solution {
   public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> freq = new HashMap<>(); 
        int l = 0 ; 
        int res = 0 ; 
        for(int r = 0 ; r<s.length() ; r++){
        	freq.computeIfAbsent(s.charAt(r), key -> 0);
            freq.put(s.charAt(r) 	, freq.get(s.charAt(r)) + 1);
             if(r-l+1 - maxFreq(freq) <=k){
                 res = Math.max(res , r-l+1);                
             }
             else{
               while(r-l+1 - maxFreq(freq) >k){
                 freq.put(s.charAt(l), freq.get(s.charAt(l)) -1);
                 l+=1; 
               }            
             }
        }
        return res;
    }

    public int maxFreq (HashMap<Character, Integer> freq){
          int max= 0 ;
         for(Map.Entry<Character,Integer> entry : freq.entrySet()){
             if(entry.getValue()>max){
                 max = entry.getValue();
             }
         }
         return max; 
    }
}
