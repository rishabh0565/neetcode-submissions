class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>(); 
        for(String str : strs){
             int[] arr = new int[26];
             for(char c: str.toCharArray()){
                 arr[c-'a']++; 
             }
             map.computeIfAbsent(Arrays.toString(arr), k-> new ArrayList<>()).add(str); 
        }
        List<List<String>> res = new ArrayList<>(); 
        for(List<String> ele : map.values())
           res.add(ele); 
        return res;    
    }
}
