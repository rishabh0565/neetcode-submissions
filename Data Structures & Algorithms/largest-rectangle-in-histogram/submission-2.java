class Solution {
    public int largestRectangleArea(int[] heights) {
        int largest = 0 ; 
        Stack<int[]> stack =  new Stack<>(); 
        for(int i = 0 ; i< heights.length ; i++){
            int start = i ; 
            while(!stack.isEmpty() && stack.peek()[0] > heights[i]){
               int[] pop =  stack.pop(); 
               int h = pop[0]; 
               int index = pop[1]; 
               largest = Math.max(largest , h * (i-index)); 
               start = index; 
            }
            stack.push( new int[]{heights[i] , start}); 
        }
        for(int[] pop: stack){
             int h = pop[0]; 
             int index = pop[1]; 
            largest = Math.max(largest,  h * (heights.length - index)); 
        }
        return largest; 
    }
}
