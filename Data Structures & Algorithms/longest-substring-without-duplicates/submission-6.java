class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0 ; int r = l; 
        HashSet<Character> set = new HashSet<>(); 
        int max = 0;
        while(l<=r && r<s.length()){
             if(!set.contains(s.charAt(r))){
                set.add(s.charAt(r)); 
                r++; 
             }
             else {
                while(!set.isEmpty() && set.contains(s.charAt(r))){
                     set.remove(s.charAt(l));
                     l++; 
                }
               set.add(s.charAt(r)); r++; 
             }
             max = Math.max(max , r-l); 
        } return max; 

    }
}
