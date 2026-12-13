class Solution {
    public int maxArea(int[] heights) {
        int l = 0; int r = heights.length-1; 
        int res = 0; 
        while(l<r){
          int val =   Math.min(heights[l],heights[r]) * (r-l); 
          if(val>res) res= val; 
           if(heights[l] < heights[r])
               l++;
           else if (heights[l] >= heights[r])   
               r--; 
          
        }
        return res; 
    }
}

