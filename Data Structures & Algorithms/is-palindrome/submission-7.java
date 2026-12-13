class Solution {
    public boolean isPalindrome(String s) {
        int l = 0  ; int r = s.length()-1 ; 
        while(l<=r){
            while(l<=r && !isAlphaNumeric(s.charAt(l))){
                 l++; 
            }
            while(l<=r && !isAlphaNumeric(s.charAt(r))){
                 r--; 
            }
             if(l<=r && Character.toLowerCase( s.charAt(l))!= Character.toLowerCase( s.charAt(r))){
                 return false; 
             }
             l++; 
             r--; 
        }
        return true; 
    }
    public boolean isAlphaNumeric(char c){
         if(c>='0' && c<='9' || c>='a' && c<='z' || c>='A' && c<='Z'){
             return true;
         } return false;
    }
}
