class Solution {
    public boolean checkInclusion(String s1, String s2) {
         HashMap<Character,Integer> need = new HashMap<>(); 
         HashMap<Character,Integer> have = new HashMap<>(); 
         for(int i = 0 ; i< s1.length() ; i++){
             need.put(s1.charAt(i) , need.getOrDefault(s1.charAt(i), 0)+ 1);
         }
         int l = 0 ; int r = 0 ; 
         while(r<s2.length()){
             have.put(s2.charAt(r), have.getOrDefault(s2.charAt(r), 0)+1);
             r++; 
             if(r-l>s1.length()){
                 int val = have.get(s2.charAt(l));
                 if(val==1) have.remove(s2.charAt(l)); 
                 else{
                    have.put(s2.charAt(l), have.get(s2.charAt(l)) - 1); 
                 } 
                 l++; 
             }
             if(need.equals(have))
              return true; 
         }
      return false; 
    }
}
