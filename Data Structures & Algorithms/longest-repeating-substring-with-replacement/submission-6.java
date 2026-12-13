class Solution {
    public int characterReplacement(String s, int k) {
    int l = 0 ; int r = l; int maxf = 0; 
	        HashMap<Character , Integer> map = new HashMap<>(); 
	        int res = 0 ; 
	        while(r<s.length()){
	            map.put(s.charAt(r) , map.getOrDefault(s.charAt(r),0)+ 1); 
	            maxf = Math.max(maxf, map.get(s.charAt(r))); 
	            if(r-l+1 - maxf <=k){
	                  res = Math.max(res, r-l+1); 
	                 
	            }
	            else{
	                 while(r-l+1 - maxf > k){
	                     map.put(s.charAt(l) , map.get(s.charAt(l)) -1 );
	                     l++;
	                 }
	            }   
	          r++;

	        }
	         return res; 
}
}

