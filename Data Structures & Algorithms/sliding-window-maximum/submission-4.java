class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(k>nums.length)
        return new int[]{-1}; 

        int l = 0 ; int r = 0;  
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        int [] res = new int[nums.length-k+1];  
        while(r<nums.length){
            while(!queue.isEmpty() && nums[queue.peekLast()]<nums[r]){
                 queue.pollLast(); 
            } 
            queue.offerLast(r); 
            if(queue.peekFirst()<l)
               queue.pollFirst(); 

             if(r-l+1==k){
                 res[l] = nums[queue.peekFirst()]; 
                 l++; 
             }  
             r++; 
        }
        return res; 
    }
}
