class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        getSums(0 , nums , 0 , new ArrayList<>(), target); 
        return res; 
    }
    public void getSums(int i , int[] arr,int sum , List<Integer> ans, int target){
       	if (sum == target) {
			List<Integer> a = new ArrayList<>();
			a.addAll(ans);
			res.add(a);
			return;
		}

		if (i >= arr.length || sum > target) {
			return;
		}

		ans.add(arr[i]);
		getSums(i, arr, sum + arr[i], ans, target);
		ans.remove(ans.size() - 1);
		getSums(i + 1, arr, sum, ans, target);
	
    }
}
