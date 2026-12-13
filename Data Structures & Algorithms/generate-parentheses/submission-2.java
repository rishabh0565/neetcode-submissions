class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>(); 
          generate(res, 0 , 0 , n , new StringBuilder("")); 
          return res; 
    }
    public void generate(List<String> res , int open , int close , int n , StringBuilder sb){
         if(open == n && close == n)
         {   res.add(sb.toString()); 
         return ;  
            }
            if(open<n){
                sb.append("("); 
         generate(res, open+1, close , n , sb); 
         sb.deleteCharAt(sb.length()-1); 
            }
          if(close<open){
                sb.append(")"); 
         generate(res, open, close+1 , n , sb); 
         sb.deleteCharAt(sb.length()-1); 
            }

    }
}
