class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> stack = new Stack<>(); 
         int max = 0 ; 
         for(int i = 0 ; i<heights.length ; i++){
             if(stack.isEmpty()){
                 stack.push(new int[]{heights[i] , i}); 
             }
            else{  int index = i ;
             while(!stack.isEmpty() && stack.peek()[0] > heights[i]){
                 int[] pop = stack.pop(); 
                index = pop[1]; 
                 int prevh = pop[0]; 
                 max = Math.max(max,prevh * (i-index));
              } 
              stack.push(new int[]{heights[i] , index}); 
            }
            
         }
         // to check remainig retangles from total length of histogram chart . 

          for(int [] a: stack){
              int h = a[0]; 
              int id = a[1]; 
               max = Math.max(max ,  h * (heights.length-id));
          }
          return max; 
    }
}
