class MinStack {
    Stack<Integer> stack ;
     Stack<Integer> minStack;
    public MinStack() {
       stack  = new Stack<>(); 
      minStack = new Stack<>(); 
    }
    
    public void push(int val) {
        if(minStack.isEmpty()){
            minStack.push(val); 
        }
        else{
            if(minStack.peek() >= val){
               minStack.push(val); 
            }
        }
        stack.push(val); 
    }
    
    public void pop() {
        if(!stack.isEmpty()){
            int pop = stack.pop(); 
        if(!minStack.isEmpty()){
            if(pop <= minStack.peek()){
                minStack.pop(); 
            }
        }

        }
    }
    
    public int top() {
        return stack.peek(); 
    }
    
    public int getMin() {
        return minStack.peek(); 
    }
}
