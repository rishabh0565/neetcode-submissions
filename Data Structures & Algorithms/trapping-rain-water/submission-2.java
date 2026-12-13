class Solution {
    public int trap(int[] height) {
        int [] leftMax = new int[height.length] ;
        int [] rytMax = new int[height.length]; 
        for(int i = 0 ; i< height.length ; i++){
             if(i==0)
             leftMax[i] = height[i]; 
             else
             leftMax[i] = Math.max(leftMax[i-1] , height[i]); 
        }
          for(int i = height.length-1 ; i>=0 ; i--){
             if(i==height.length-1)
             rytMax[i] = height[i]; 
             else
             rytMax[i] = Math.max(rytMax[i+1] , height[i]); 
        }

        int res = 0 ; 
        for(int i = 0 ; i < height.length ; i++){
            int m =  Math.min(leftMax[i] , rytMax[i]);
            if( m-height[i] > 0)
              res+=(m-height[i]);  
        }
        return res;

    }
}
