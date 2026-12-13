class Solution {
    public int[]maxSlidingWindow(int[] nums, int k) {
		int[] res = new int[nums.length - k + 1];
		int l = 0;
		int r = 0;
		Deque<Integer> queue = new ArrayDeque<>();
		while (l <= r && r < nums.length) {
			while (!queue.isEmpty() && nums[queue.peekLast()] < nums[r]) {
				queue.pollLast();
			}
			queue.offerLast(r);
			if(queue.peekFirst() < l){
                queue.pollFirst(); 
            }

			if (r - l + 1 == k) {
				res[l] = nums[queue.peekFirst()];
                l++; 
			}
			r++;
		}
		return res;
	}
}
