class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double> time = new Stack<>();
		int[][] pair = new int[position.length][2];
		for(int i = 0 ; i<position.length; i++){
			  pair[i][0] =  position[i]; 
			  pair[i][1] =  speed[i]; 
		}
		Arrays.sort( pair,(a,b) -> b[0] - a[0]); 
		for(int i = 0 ; i<position.length; i++){
			 if(time.isEmpty())
			    time.push( ((double) target-pair[i][0])/pair[i][1] );
			 else{
				  double t =  ((double) target-pair[i][0])/pair[i][1];
				 if(t>time.peek()){
					time.push(t);  
				 }
			 }	
		}
		return time.size(); 
    }
}
