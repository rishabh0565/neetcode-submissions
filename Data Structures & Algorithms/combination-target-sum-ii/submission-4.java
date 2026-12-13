class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    int sum = 0; 
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates); 
        find(candidates,new ArrayList<>(),0,target); 
        return res; 
    }

    public void find(int[] candidates, ArrayList<Integer> curr, int i ,int target){
         
         if(sum == target){
             res.add(new ArrayList<>(curr));
             return; 
          }
          if(i>=candidates.length || sum>target){
             return; 
          }
          
          curr.add(candidates[i]); 
          sum+=candidates[i]; 
          find(candidates,curr,i+1,target); 
          curr.remove(curr.size()-1); 
          sum-=candidates[i];     
        while(i+1<candidates.length && candidates[i] == candidates[i+1])
         i+=1; 
          find(candidates,curr,i+1,target);     
    }
}
