class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0 ; int r = l; 
		HashMap<Character, Integer> map = new HashMap<>(); 
		int maxf = 0; 
		int max = 0; 
		while(r<s.length()){
			if(!map.containsKey(s.charAt(r))){
				 map.put(s.charAt(r), 1); 
				 if(maxf<map.get(s.charAt(r))) 
				   maxf=map.get(s.charAt(r)); 
				 
			}
			else{
				 map.put(s.charAt(r), map.get(s.charAt(r))+1); 
				 if(maxf<map.get(s.charAt(r))) 
				   maxf=map.get(s.charAt(r)); 
				 
			}
			if(r-l+1-maxf<=k){
				 max = Math.max(max, r-l+1); 
			}
			while(l<r && r-l+1-maxf>k){
				 map.put(s.charAt(l), map.get(s.charAt(l))-1);
				 l++; 
			}
			r++; 
		}
		return max; 
    }
}
