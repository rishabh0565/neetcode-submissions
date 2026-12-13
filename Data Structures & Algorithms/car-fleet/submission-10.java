class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] cars = new int[position.length][2]; 
        for(int i = 0 ; i < position.length ; i++){
            cars[i][0] = position[i]; 
            cars[i][1] = speed[i]; 
        }
       Arrays.sort(cars, (a,b)-> Integer.compare(a[0] , b[0])); 
       Stack<Double> stack = new Stack<>();  
       for(int i  = cars.length-1 ;  i>=0 ; i--) {
              double pos = cars[i][0];
             double sp = cars[i][1]; 
               double time  =  (double) ((target-pos)/sp); 
             if(stack.isEmpty()){
                stack.push(time); 
             }
             else if(stack.peek() < time){
                 stack.push(time); 
             }
       }
       return stack.size(); 

   }
}
