class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); 
        find(res, nums, 0 , new ArrayList<>()); 
        return res;
    }
    public void find(List<List<Integer>>  res,int[] arr, int i , List<Integer> curr){
         if(i>=arr.length){
           List<Integer> ans =  new ArrayList<>(); 
           ans.addAll(curr); 
           res.add(ans); 
           return;
         }
         curr.add(arr[i]); 
         find(res, arr, i+1, curr); 
         curr.remove(curr.size()-1);
         while(i+1<arr.length && arr[i]==arr[i+1]){
             i++; 
         } 
         find(res, arr, i+1, curr); 
    }
}
