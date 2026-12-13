class Solution {
    public int trap(int[] height) {
     int max = 0; 
     int [] leftMax = new int[height.length]; 
     int [] rightMax = new int[height.length];  

     for(int i = 0 ; i < height.length; i++){
         if(i==0){
             leftMax[i] = height[i]; 
         }
         else{
           leftMax[i] = Math.max(leftMax[i-1], height[i]); 
         }
     }  
     for(int i = height.length-1 ; i >= 0; i--){
         if(i==height.length-1){
             rightMax[i] = height[i]; 
         }
         else{
            rightMax[i] = Math.max(rightMax[i+1], height[i]); 
         }
     }

     for(int i = 1 ; i < height.length-1; i++){
          int left = leftMax[i]; 
          int right = rightMax[i]; 
         int water =  Math.min(left,right) - height[i]; 
         if(water>0){
             max+=water;
        }
     }
      return max;   
    }
}
