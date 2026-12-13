class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates); 
        find(candidates,target,0,0,new ArrayList<>());
        return res;  
    }

    public void find(int[] arr , int target, int sum, int i, List<Integer> curr){
             if(sum == target){
                 res.add(new ArrayList<>(curr)); 
                  return;
             }
            
         if(i>=arr.length || sum>target)
             return;
        
        curr.add(arr[i]); 
        sum+=arr[i];      
        find(arr, target, sum, i+1, curr); 
        curr.remove(curr.size()-1); 
        sum-=arr[i]; 
        while(i+1<arr.length && arr[i] == arr[i+1])
         i+=1; 
        find(arr, target, sum, i+1, curr); 
    }
}
