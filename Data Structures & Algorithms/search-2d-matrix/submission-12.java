class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int top = 0; int bottom = matrix.length-1;
        int row = 0; 
        while(top<=bottom){
            int mid = top+(bottom-top)/2; 
            if(matrix[mid][0] > target){
                bottom = mid-1;  
            }
           else if(matrix[mid][matrix[0].length-1] < target){
                top = mid+1;  
            }
            else{
                row = mid; 
                break; 
            }
        }

        int l = 0 ; int r = matrix[row].length-1; 
        while(l<=r){
             int mid  = l+(r-l)/2; 
             if(matrix[row][mid]>target){
                 r = mid-1; 
             }
             else if(matrix[row][mid]<target){
                l = mid+1;   
             }
             else{
                 return true; 
             }
        }
        return false; 
    }
}
