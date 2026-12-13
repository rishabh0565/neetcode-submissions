class Solution {
    public int trap(int[] height) {
        int res = 0 ; 
         int[] left = new int[height.length]; 
         int[] right = new int[height.length];
         for(int i = 0 ; i<height.length ; i++ ){
             if(i == 0)  left[i] = height[i];
             else if(left[i-1] > height[i]){
                   left[i] = left[i-1];
             }
             else left[i] = height[i];
         } 
         for(int i = height.length -1 ; i>=0 ; i-- ){
             if(i == height.length-1 )  right[i] = height[i];
             else if(right[i+1] > height[i]){
                   right[i] = right[i+1];
             }
             else  right[i] = height[i];
         }

         for(int i = 1 ; i< height.length -1; i++){
            int h = 0 ;
            
                   h = Math.min(left[i], right[i]);
        
             if(h>0)
              res+= (h - height[i]); 
            

         } 
         return res; 
    }
}
