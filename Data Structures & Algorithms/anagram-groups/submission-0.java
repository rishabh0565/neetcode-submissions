class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map =  new HashMap<>(); 
        ArrayList<ArrayList<String>> res = new ArrayList<>(); 
        for(String s : strs){ 
               int[] arr = new int[26]; 
               for(char c : s.toCharArray()){
                    int index =  c-'a'; 
                    arr[index] = arr[index]+1; 
               }
              map.computeIfAbsent(Arrays.toString(arr) , k-> new ArrayList()).add(s);
        }
        return new ArrayList(map.values()); 
    }
}
