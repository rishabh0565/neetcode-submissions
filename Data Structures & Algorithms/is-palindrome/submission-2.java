class Solution {
    public boolean isPalindrome(String s) {
        for(int l = 0,r = s.length() - 1; l<r ; l++,r--){
          while(l<r && !isAlphaNum(s.charAt(l))){
              l++; 
           }   
           while(l<r && !isAlphaNum(s.charAt(r))){
            r--; 
           }
           if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
               return false;
           }


        }
        return true;
    }
    public boolean isAlphaNum(char c ){
         if((c >= 'a' && c<= 'z' )|| (c>='A' && c<='Z') ||(c>='0' && c<='9') ){
              return true; 
         }
         return false; 
    }
}
