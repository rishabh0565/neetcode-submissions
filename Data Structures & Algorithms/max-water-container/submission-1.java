class Solution {
    public int maxArea(int[] heights) {
         int  l = 0 ; int r = heights.length-1; 
         int max = 0 ; 
         while(l<r){
             int wid = r-l; 
             int h = Math.min(heights[l] , heights[r]); 
             max = Math.max(max , wid * h ); 
             if(heights[l] > heights[r]){
                 r--; 
             }
             else{
                l++; 
             }
         }
         return max; 
    }
}
