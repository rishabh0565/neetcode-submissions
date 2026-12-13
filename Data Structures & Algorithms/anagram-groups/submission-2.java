class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>(); 
        HashMap<String , ArrayList<String>> map = new HashMap<>(); 
        for(String s : strs ){
             int[] blueprint = new int[26]; 
             for(char c : s.toCharArray()){
                 blueprint[c-'a']++; 
             }
             map.computeIfAbsent(Arrays.toString(blueprint) ,  k -> new ArrayList()).add(s); 
        }
        for(Map.Entry<String, ArrayList<String>> entry : map.entrySet()){
             res.add(entry.getValue()); 
        }
        return res; 
    }
}
