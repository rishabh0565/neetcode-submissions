class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>(); 
        HashMap<String,List<String>> map = new HashMap<>();
        for(String str : strs){
             int[] pattern = new int[26]; 
             for(char c : str.toCharArray()){
                 pattern[c-'a']++; 
             }
            map.computeIfAbsent( Arrays.toString(pattern) , x -> new ArrayList<>()).add(str); 
        }
        for(Map.Entry<String,List<String>> entry : map.entrySet()){
             res.add(entry.getValue()); 
        }
        return res; 
    }
}
