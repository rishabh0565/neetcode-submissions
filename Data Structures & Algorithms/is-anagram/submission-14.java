class Solution {
    public boolean isAnagram(String s, String t) {
        char[] c1= new char[26];
        char[] c2= new char[26];
        for(char c  : s.toCharArray()){
             c1[c-'a']++; 
        }
        for(char c  : t.toCharArray()){
             c2[c-'a']++; 
        }
        if(Arrays.toString(c1).equals(Arrays.toString(c2))){
             return true; 
        }
        return false; 

    } 
}
