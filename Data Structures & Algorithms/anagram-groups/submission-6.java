class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>(); 
        List<List<String>> result = new ArrayList<>(); 
        
        for(String s : strs){
            int [] chars = new int[26]; 
            for(char c: s.toCharArray()){
                chars[c-'a']++; 
            }
           String ans =  Arrays.toString(chars); 
            if(!map.containsKey(ans)){
              List<String> list =    new ArrayList<String>();
               list.add(s); 
               map.put(ans, list); 
            }
            else{
                 map.get(ans).add(s); 
            }      
        }

       for (Map.Entry<String, List<String>> entry : map.entrySet()) { result.add( entry.getValue()); 
        }
        return result; 
    }
}
