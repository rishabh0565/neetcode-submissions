class Solution {
    public int largestRectangleArea(int[] heights) {
    int max = 0;
		Stack<int[]> stack = new Stack<>();
		for (int i = 0; i < heights.length; i++) {
			int start = i;
			while (!stack.isEmpty() && stack.peek()[0] > heights[i]) {
				int[] popped = stack.pop();
				int h = popped[0];
				int index = popped[1];
				max = Math.max(h * (i - index), max);
				start = index;
			}
			stack.push(new int[] { heights[i], start });
		}

		while (!stack.isEmpty()) {
			int[] pop = stack.pop();
			max = Math.max(max, pop[0] * (heights.length - pop[1]));
		}

		return max;
	}
}
