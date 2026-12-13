class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0 ; int r = l; 
        HashSet<Character> set = new HashSet<>(); 
        int max = 0; 
        while(r<s.length()){
            if(!set.contains(s.charAt(r))){
                set.add(s.charAt(r)); 
                r+=1; 
            }  
            else {
                 while(set.contains(s.charAt(r))){
                      set.remove(s.charAt(l)); 
                         l+=1;                    
                 }
                 set.add(s.charAt(r));
                 r+=1; 
            } 
            max =   Math.max(max, set.size());  
        }
        return max;
    }
}
