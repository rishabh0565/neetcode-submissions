class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList> map =  new HashMap<>(); 
        for(String s: strs){
            int [] arr = new int[26]; 
            for(char c : s.toCharArray()){
                 arr[c-'a']++;
             }
             map.computeIfAbsent(Arrays.toString(arr),k->new ArrayList<>()).add(s);
        }
       List<List<String>> res = new ArrayList<>(); 
        for(List<String> ele : map.values())
           res.add(ele); 
        return res;  
    }
}
