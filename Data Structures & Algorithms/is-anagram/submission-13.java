class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) return false;
        char[] arrs = new char[26]; 
        char[] arrt = new char[26]; 
        for(char c : s.toCharArray())
            arrs[c- 'a']++; 

         for(char c : t.toCharArray())
            arrt[c-'a']++; 
         if(Arrays.toString(arrs).equals(Arrays.toString(arrt))){
              return true; 
         }      
         return false; 
        
    }
}
