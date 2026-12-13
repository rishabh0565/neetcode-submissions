class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashMap<Character,Character> pair = new HashMap<>(); 
        pair.put(']','['); 
        pair.put(')','('); 
        pair.put('}','{');
        
        for(char c : s.toCharArray()){
             if(c == '{' || c=='(' || c=='[' )
               stack.push(c); 
              else{
                 if(!stack.isEmpty() && stack.peek() == pair.get(c)){
                    stack.pop(); 
                 }
                 else{
                    return false; 
                 }
              } 
        }
        if(stack.isEmpty())
         return true; 
        return false;  
    }
}
