public class Solution {
    public int largestRectangleArea(int[] heights) {
         int max = 0 ; 
        for(int i = 0 ; i < heights.length ; i++){ 
            int leftMost = i - 1 ; 
            int rightMost = i+1 ; 
            while(leftMost >=0 && heights[i] <= heights[leftMost]){
                leftMost--; 
            }
            while(rightMost<= heights.length-1  && heights[i] <= heights[rightMost]){
                rightMost++; 
            }
            leftMost++; 
            rightMost--; 
            max = Math.max(max , heights[i] * (rightMost - leftMost + 1)); 
        }
         return max ; 
    }
}