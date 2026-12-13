class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double> stack = new Stack<>(); 
        int[][] ps = new int[position.length][2]; 
        for(int i = 0 ; i<speed.length ; i++){
             ps[i][0] = position[i]; 
             ps[i][1] = speed[i]; 
        } 
        Arrays.sort(ps,(a,b) -> a[0]-b[0]);
        for(int i = position.length-1; i>=0; i--){
            double pos = ps[i][0];
            double sp = ps[i][1]; 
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
