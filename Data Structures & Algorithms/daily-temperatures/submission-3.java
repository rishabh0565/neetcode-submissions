class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack <int[]> stack = new Stack<>(); 
        int[] arr = new int[temperatures.length]; 
        for(int i = 0 ; i < temperatures.length ; i++){
            if(stack.isEmpty()){
                 stack.push( new int[] {temperatures[i] , i}); 
            }
            else{
                 while(!stack.isEmpty() && stack.peek()[0] < temperatures[i]){
                      int[] pop = stack.pop();
                      arr[pop[1]] = i - pop[1];  
                 }
            }
            stack.push(new int[] {temperatures[i] , i}); 
        }
        return arr; 
    }
}
