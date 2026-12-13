class Solution {
  	    public int carFleet(int target, int[] position, int[] speed) {
		       int [][] ps =  new int[position.length][2]; 
		       for(int i = 0 ; i < position.length ; i++){
		           ps[i][0] = position[i]; 
		           ps[i][1] = speed[i]; 
		       }
		       Arrays.sort(ps, (a,b) -> Integer.compare(a[0] , b[0])); 
		       Stack<Double> stack = new Stack<>(); 	       
		       for(int i = position.length-1 ; i>=0; i--) {
		    	   int [] pair = ps[i]; 
		    	    stack.push( (double)(target -  pair[0])/pair[1]);
		    	    if(stack.size()>=2 &&  stack.peek() <= ( stack.get(stack.size()-2) )){
			        	 stack.pop(); 
			         }  
		       }

		       return stack.size(); 
	    }
}
