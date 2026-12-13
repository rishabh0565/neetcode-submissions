class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>(); 
        HashMap<String, List<String>>  map = new HashMap<>(); 
        for(String s : strs){
             int[] a = new int[26]; 
             for(char c : s.toCharArray()){
                a[c-'a']++;
             }
             String blue = Arrays.toString(a); 
           if(map.containsKey(blue)){
                map.get(blue).add(s); 
           }
           else{
             ArrayList<String> list = new ArrayList(); 
             list.add(s); 
             map.put(blue, list); 
           }
         
         
        }
          for (Map.Entry<String,List<String>> entry : map.entrySet()){
               res.add(entry.getValue()); 
           }
        return res; 
    }  
}
