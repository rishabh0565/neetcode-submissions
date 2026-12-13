class MinStack {
    Stack<Integer> stack = new Stack<>(); 
    Stack<Integer> minStack = new Stack<>(); 
    public MinStack() {
        stack = new Stack<>(); 
        minStack = new Stack<>(); 
    }
    
    public void push(int val) {
        if(stack.isEmpty()){
             minStack.push(val); 
        }
        else if(minStack.peek() >= val){
             minStack.push(val);       
        }
          stack.push(val); 
    }
    
    public void pop() {
        if(!stack.isEmpty()){
            int pop =  stack.pop();
            if(minStack.peek() == pop) minStack.pop(); 
        }
    }
    
    public int top() {
        return stack.peek(); 
    }
    
    public int getMin() {
        return minStack.peek();  
    }
}
