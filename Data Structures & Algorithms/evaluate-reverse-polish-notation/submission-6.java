class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>(); 
        for(String s : tokens){
             if(s.equals("*")){
               int first =   stack.pop(); 
               int second =   stack.pop(); 
               stack.push(first*second); 
             }
            else if(s.equals("+")){
                  int first =   stack.pop(); 
               int second =   stack.pop(); 
               stack.push(first+second); 
             }
             else if(s.equals("/")){
                  int first =   stack.pop(); 
               int second =   stack.pop(); 
               stack.push(second/first); 
             }
             else if(s.equals("-")){
                  int first =   stack.pop(); 
               int second =   stack.pop(); 
               stack.push( second-first); 
             }
             else{
                stack.push(Integer.valueOf(s)); 
             }
        }

        return stack.peek(); 
    }
}
