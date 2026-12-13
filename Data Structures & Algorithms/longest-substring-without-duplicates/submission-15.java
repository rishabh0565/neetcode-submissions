class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0 ; int r = 0 ; 
        int max = 0 ; 
        HashSet<Character> set = new HashSet<>(); 
        while(r<s.length()){
            char left = s.charAt(l);
            char right = s.charAt(r);
            if(!set.contains(right)){
                set.add(right); 
                r++; 
               
            }
            else{
                 while(set.contains(right)){
                     set.remove(left); 
                     l++; 
                     left = s.charAt(l);
                 }
                 set.add(right); 
                 r++; 
            }
             max = Math.max(max, r-l); 
        }
        return max; 
    }
}
