class Solution {
    public boolean isPalindrome(String s) {
        int l = 0 ; int r = s.length()-1; 
        while(l<=r){
            while(l<r && !isAlphanumeric(s.charAt(l))) l++; 
                 
            while(l<r && !isAlphanumeric(s.charAt(r))) r--; 

            if(Character.toLowerCase(s.charAt(l)) ==Character.toLowerCase(s.charAt(r))) {
              l++; r--; 
            } 
            else{
               return false; 
            }
        }
        return true; 
    }
    public boolean isAlphanumeric(char c){
        if(Character.isAlphabetic(c) || Character.isDigit(c)){
            return true; 
        }
        return false; 
    }
}
