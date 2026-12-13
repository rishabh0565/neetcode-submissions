class Solution {
   public List<String> generateParenthesis(int n) {
	        ArrayList<String> result = new ArrayList<String> () ; 
	        int open = 0 ; int close = 0 ; 
	 generateBrackets(open , close, result, n, new StringBuilder(""));
	 return result ; 
	    }
	    public void generateBrackets(int open , int close , ArrayList<String> result , int n, StringBuilder stringBuilder){ 
	        String s = stringBuilder.toString();
	       if(open == n && close == n ){
	            result.add(stringBuilder.toString()); 
	            return;         
	       }  
	        if(open<n) {
		         stringBuilder.append("("); 
		         generateBrackets(open+1 , close , result ,n ,  stringBuilder);
                 stringBuilder.deleteCharAt(stringBuilder.length()-1);      
	       }
	             
	       if(close < open){
	          stringBuilder.append(")") ;     
	            generateBrackets(open , close+1 , result ,n ,  stringBuilder);
	            stringBuilder.deleteCharAt(stringBuilder.length()-1);    
	      }
	         
	       
	    } 
}
