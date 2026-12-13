class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> stack = new Stack<>(); 
		int res[] = new int [temperatures.length]; 
		for(int i = 0 ; i< temperatures.length ; i++){
			 while(!stack.isEmpty() && stack.peek()[0]<temperatures[i]){
                 int[] pop =  stack.pop();
				 res[pop[1]] =  i - pop[1]; 
			 }
			 
			 if(stack.isEmpty() || stack.peek()[0]>=temperatures[i]){
				 stack.push(new int[]{temperatures[i], i}); 
			 }
		}
		while(!stack.isEmpty()){
			 int[] pop =  stack.pop();
			 res[pop[1]] =  0;  
		}
		return res;
    }
}
