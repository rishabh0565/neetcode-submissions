class Solution {
   	 public int[] maxSlidingWindow(int[] nums, int k) {
	       ArrayDeque<Integer> deque = new ArrayDeque<Integer>(); 
           int l = 0 ; int r  = 0 ; 
           int[] res = new int[nums.length - k+1]; 
        while(r<nums.length){
             while(!deque.isEmpty() && nums[deque.peekLast()]<nums[r]){
                 deque.pollLast(); 
             }
             deque.offerLast(r); 
             if(deque.peekFirst()<l){
                deque.pollFirst();
             }
             if(r-l+1 == k){
                 res[l] = nums[deque.peekFirst()];
                 l++; 
             }
             r++; 
        }
        return res;
     }
}
