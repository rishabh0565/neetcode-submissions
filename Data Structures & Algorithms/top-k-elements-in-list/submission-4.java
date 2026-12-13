class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       ArrayList<Integer>[] res = new ArrayList[nums.length + 1];
		for (int i = 0; i < nums.length + 1; i++) {
			res[i] = new ArrayList<>();
		}
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i : nums) {
			map.put(i, map.getOrDefault(i, 0) + 1);
		}
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			Integer value = entry.getValue();
			res[value].add(entry.getKey());
		}
		int[] ans = new int[k];
		int count = 0;
		for (int i = res.length - 1; i >= 0; i--) {
			if (res[i].size() == 0)
				continue;
			for (int ele : res[i]) {
				if (count <= k)
					ans[count++] = ele;
			}
			if (count == k)
				return ans;
		}
		return ans;

    }
}
