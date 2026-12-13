class Solution {
    List<List<Integer>>  res = new ArrayList<>(); 
    public List<List<Integer>> permute(int[] nums) {
        boolean [] visited = new boolean[nums.length]; 
        find(nums,  visited , new ArrayList<>());
        return res;  
    }

    public void find(int[] arr, boolean[] visited, List<Integer> curr ){
        if (curr.size() == arr.length) {
			res.add(new ArrayList<>(curr));
			return;
		}
		for (int j = 0; j < arr.length; j++) {
			if (!visited[j]) {
				visited[j] = true;
				curr.add(arr[j]);
				find(arr, visited, curr);
				curr.remove(curr.size() - 1);
				visited[j] = false;
			}
		}
    }
}
