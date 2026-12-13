class Solution {

    public String encode(List<String> strs) {
      StringBuilder sb = new StringBuilder("");
      for(String s : strs){
         int l = s.length(); 
         sb.append(l + "#" + s); 
      }
      return sb.toString(); 
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>(); 
        StringBuilder sb = new StringBuilder(""); 
        int i = 0 ; 
        while(i<str.length()){ 
             int number = 0 ; 
             while(str.charAt(i) != '#'){
                 sb .append( str.charAt(i) );    
               number = Integer.valueOf(sb.toString()); 
               i++; 
             }
             i++; 
            sb.setLength(0);
        while(number>0){
             sb.append(str.charAt(i));
             i++; 
             number--; 
        }
    
        res.add(sb.toString()); 
        sb.setLength(0);  
        }
        return res; 
    }
}
