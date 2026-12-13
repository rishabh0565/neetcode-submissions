class Solution {
 public static int[] topKFrequent(int[] nums, int k) {
		ArrayList<Integer>[] res = new ArrayList[nums.length + 1];
		for (int i = 1; i <= nums.length; i++)
			res[i] = new ArrayList<>();

		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i : nums) {
			map.put(i, map.getOrDefault(i, 0) + 1);
		}
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			int value = entry.getValue();
			int key = entry.getKey();
			res[value].add(key);
		}
		int[] ans = new int[k];
		int count = 0;
		for (int i = res.length - 1; i >= 1; i--) {
			for (int o = 0; o < res[i].size() && count < k; o++) {
				ans[count++] = res[i].get(o);
			}
		}
		return ans;
	}
}
