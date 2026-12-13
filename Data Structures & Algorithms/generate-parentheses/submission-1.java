class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>() ; 
        generate(result, 0 , 0 , n , new StringBuilder("")); 
       return result; 
    }

    public void generate( List<String> result , int open, int close  , int n , StringBuilder s ){ 
          if(open == n && close == n){
              result.add(s.toString()); 
             return ; 
          }
          if(open<n){
             s.append("("); 
             generate(result , open+1 , close,n , s ); 
             s.deleteCharAt(s.length()-1); 
          }
          if(close<open){
            s.append(")"); 
             generate(result,open, close+1,n, s); 
             s.deleteCharAt(s.length()-1); 
          }
    }
}
