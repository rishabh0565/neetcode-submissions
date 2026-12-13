class Solution {
   public int characterReplacement(String s, int k) {
	        int l = 0 ; int r = 0;
	        int max = 0; 
	        int maxFreq = 0; 
	        HashMap<Character, Integer> map = new HashMap<>(); 
	        if(s.length() == 0 || s.length()==1){
	             return s.length(); 
	        }
	        while(r<s.length()){
	           if(!map.containsKey(s.charAt(r))){
	               map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
	               if(maxFreq<map.get(s.charAt(r)))
	                  maxFreq = map.get(s.charAt(r));  
	                  r++; 
	           }
	           else{
	               map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
	               if(maxFreq<map.get(s.charAt(r)))
	                  maxFreq = map.get(s.charAt(r));  
	               r++;
	           }
	           if(((r-l) - maxFreq <= k )){
	             max = Math.max(max, r-l); 
	           }
	           else{
	               while(l<r && ((r-l) - maxFreq > k)){
	                   map.put(s.charAt(l),map.get(s.charAt(l))-1); 
	                   l++; 
	               }
	           }
	        }
	        return max; 
	    }
}
