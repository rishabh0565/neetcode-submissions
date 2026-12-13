class Solution {
   int[] topKFrequent(int[] nums, int k) {
		ArrayList<Integer>[] freq = new ArrayList[nums.length+1];
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i : nums) {
			map.put(i, map.getOrDefault(i, 0) + 1);
		}
		for (int i = 0; i < nums.length+1; i++) {
			freq[i] = new ArrayList<>();
		}
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			int value = entry.getValue();
			freq[value].add(entry.getKey());
		}
		int[] res = new int[k];
		int resIndex = 0;
		for (int i = freq.length - 1; i >= 0 && resIndex < k; i--) {
			for (int num : freq[i]) {
				if (resIndex < k) {
					res[resIndex++] = num;
				}
			}
		}
		return res;
	}
}
