class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); 
        find(nums,0,new ArrayList<>()); 
        return res; 
    }

    public void find(int[] arr, int i , ArrayList<Integer> curr){
         if( i == arr.length){
             res.add(new ArrayList<>(curr)); 
              return; 
         }
         curr.add(arr[i]); 
         find(arr,i+1,curr); 
         curr.remove(curr.size() -1); 
           while (i + 1 < arr.length && arr[i] == arr[i + 1]) {
            i++;
        }
         find(arr,i+1,curr); 

    }
}
