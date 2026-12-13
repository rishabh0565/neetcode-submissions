class Solution {
    public boolean isPalindrome(String s) {
        String str2 = s.toLowerCase();
        int l = 0 ; int r = str2.length()-1;
        while(l<r) {
           while(l<r && !Character.isLetterOrDigit( str2.charAt(l)))  l++; 
             while(l<r && !Character.isLetterOrDigit( str2.charAt(r)))  r--; 
              
             if(str2.charAt(l) != str2.charAt(r))  return false; 

           l++ ; r--;   
        }
        return true;

    }
}
