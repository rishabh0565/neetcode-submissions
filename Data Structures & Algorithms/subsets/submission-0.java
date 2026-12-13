class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        getSubsets(0,new ArrayList<>(),nums); 
        return res; 
    }
    public void getSubsets(int i , List<Integer> ans,int[] arr){
      if (i >= arr.length) {
			List<Integer> a = new ArrayList<>();
			a.addAll(ans);
			res.add(a);
			return;
		}
		ans.add(arr[i]);
		getSubsets(i + 1, ans, arr);
		ans.remove(ans.size() - 1);
		getSubsets(i + 1, ans, arr);      
    }
}
