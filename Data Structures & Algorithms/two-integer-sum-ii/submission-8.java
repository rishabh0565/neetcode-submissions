class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0 ; int r = numbers.length-1;
        while(l<=r){
             int ans = numbers[r] + numbers[l];
             if(ans<target){
                 l++;
             } 
             else if(ans>target){
                r--; 
             }
             else{
                break;
             }
        }
        return new int[]{l+1, r+1}; 
    }
}
