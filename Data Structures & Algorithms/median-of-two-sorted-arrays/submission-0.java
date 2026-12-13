class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int [] arr  =  new int[nums1.length + nums2.length]; 
        for(int i = 0 ; i < nums1.length; i++){
             arr[i] = nums1[i]; 
        }
        int index  = nums1.length; 
        for(int i = 0 ; i< nums2.length ; i++ ){
             arr[index++] = nums2[i]; 
        }
        Arrays.sort(arr); 
        if(arr.length%2 == 0 ){
              int m =  arr.length/2;
              return (double)(arr[m] + arr[m-1])/2; 
                 
        }
        else{
           int m =  arr.length/2;
            return  (double)arr[m]; 
        }
        
    }
}
