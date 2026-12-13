class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>(); 
        for(int i = 0 ; i< strs.length ; i++){
          int [] chars = new int [26]; 
          for(char c : strs[i].toCharArray()){
             chars[c-'a']++; 
          }
          String id = Arrays.toString(chars); 
          map.computeIfAbsent(id , v -> new ArrayList<>()).add(strs[i]); 
        }
        List<List<String>> res = new ArrayList<>(); 
        for(List<String> list : map.values()){
            res.add(list);
        } 
        return res;
    }
}
