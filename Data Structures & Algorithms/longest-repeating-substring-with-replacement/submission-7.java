class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character , Integer> freqMap = new HashMap<>(); 
        int maxf = 0 ; 
        int res = 0 ; 
        int l = 0 ; 
        for(int r = 0 ;  r < s.length() ; r++){
              freqMap.put(s.charAt(r) , freqMap.getOrDefault(s.charAt(r), 0) + 1);
	            maxf = Math.max(maxf, freqMap.get(s.charAt(r))); 
             if(r-l+1 - maxf <=k){
                 
                 res = Math.max(res , r-l+1); 
             }
             else{
                 while(r-l+1- maxf>k){
                     freqMap.put(s.charAt(l) , freqMap.get(s.charAt(l))-1); 
                     l+=1; 
                 }
             }
        }
        return res; 
    }
}
