class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    public List<List<Integer>> subsets(int[] nums) {
        getSubset(0,new ArrayList<>() , nums); 
        return res;         
    }
    public void getSubset(int i, List<Integer> ans, int[] arr){
         if(i>=arr.length){
            List<Integer> curr = new ArrayList<>(); 
            curr.addAll(ans);
            res.add(curr); 
            return; 
         }
         ans.add(arr[i]); 
         getSubset(i+1,ans,arr); 
         ans.remove(ans.size()-1); 
         getSubset(i+1,ans,arr);
    }
}
