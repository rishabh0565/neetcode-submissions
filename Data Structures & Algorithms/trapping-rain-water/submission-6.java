class Solution {
    public int trap(int[] height) {
        int[] left = new int[height.length]; 
        int[] right = new int[height.length]; 
        for(int i = 0 ; i < height.length ; i++){
            if(i==0)
             left[i] = height[i]; 
             else if(height[i]>=left[i-1])
             left[i] = height[i]; 
             else{
            left[i] = left[i-1]; 
             } 
        }
        for(int i = height.length-1; i >=0 ; i--){
            if(i==height.length-1)
             right[i] = height[i]; 
             else if(height[i]>=right[i+1])
             right[i] = height[i]; 
             else{
            right[i] = right[i+1]; 
             } 
        }
        int max = 0; 

        for(int i = 1 ; i<height.length ; i++){
           int value =  Math.min(left[i],right[i])-height[i]; 
           if(value<=0) continue; 
           else  max+=value;  
        }
        return max; 
    }
}
