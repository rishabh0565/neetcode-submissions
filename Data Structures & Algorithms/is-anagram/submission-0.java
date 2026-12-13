class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
           return false; 
        }
        HashMap<Character,Integer> ss = new HashMap<>(); 
         HashMap<Character, Integer> tt = new HashMap<>(); 
         for(char c : s.toCharArray()){
              ss.put(c , ss.getOrDefault(c,0) + 1); 
         }
         for(char c : t.toCharArray()){
              tt.put(c , tt.getOrDefault(c,0) + 1); 
         }
         for(Map.Entry<Character, Integer> entry : ss.entrySet()){
             char ch = entry.getKey(); 
             int freq = entry.getValue();
             if(!(tt.containsKey(ch) && tt.get(ch) == freq)){
                 return false; 
             }
         } 
         return true; 
    }
}
