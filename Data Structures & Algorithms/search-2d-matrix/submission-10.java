class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
	        int  rows = matrix.length-1 ; int cols = matrix[0].length-1; 
	        int top = 0 ; int bot = rows; int mid = 0 ; 
	        while(top<=bot){
	             mid = top+(bot-top)/2; 
	              if(matrix[mid][0] > target){
	                 bot = mid - 1; 
	              }
	              else if (matrix[mid][cols] < target){
	                 top = mid+1 ; 
	              }
	              else{
	                 
	                 break; 
	              }
	        }

	        if(top>bot){
	            return false; 
	        }
	       int left = 0 ; int right = cols; 
	        while(left<=right){
	             int mid2 = left+(right-left)/2; 
	              if(matrix[mid][mid2] > target){
	                 right = mid2 - 1; 
	              }
	              else if (matrix[mid][mid2] < target){
	                 left = mid2+1 ; 
	              }
	              else{
	                  return true; 
	              }
	        }

	         return false;

	    }
}
