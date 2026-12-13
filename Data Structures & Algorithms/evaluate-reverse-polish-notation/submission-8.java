class Solution {
    public int evalRPN(String[] tokens) {
         Stack<Integer> stack = new Stack<>(); 
         int ans = 0; 
         for(String str : tokens){
             if(str.equals("*")||str.equals("/")||str.equals("+")||str.equals("-")){
               int second = stack.pop(); 
               int first = stack.pop(); 
               if(str.equals("+")){
                    stack.push(first+second); 
               }
                 if(str.equals("-")){
                  stack.push(first-second); 
               }
                 if(str.equals("*")){
                  stack.push(first*second); 
               }
                 if(str.equals("/")){
                  stack.push(first/second); 
               }
             }
             else{
             stack.push(Integer.valueOf(str)); 
             }
         }
         return stack.pop();
             }
}
