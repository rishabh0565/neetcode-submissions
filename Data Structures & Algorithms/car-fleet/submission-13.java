class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
      
		int[][] fleet = new int[position.length][2];
		for (int i = 0; i < position.length; i++) {
			fleet[i][0] = position[i];
			fleet[i][1] = speed[i];
		}

		Arrays.sort(fleet, (a, b) -> a[0] - b[0]);
		Stack<Double> stack = new Stack<>();
		for (int i = fleet.length - 1; i >= 0; i--) {
			double time = (double) (target - fleet[i][0]) / (double) fleet[i][1];
			if (stack.isEmpty()) {
				stack.push(time);
			} else if (stack.peek() < time) {
				stack.push(time);
			}
		}
		return stack.size();
    }
}
