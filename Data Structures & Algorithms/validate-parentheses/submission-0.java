class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>(); 
        HashMap<Character, Character> bracket = new HashMap<>(); 
        bracket.put(']' , '['); 
        bracket.put('}' , '{'); 
        bracket.put(')', '('); 

        for(char c : s.toCharArray()){
             if(bracket.containsKey(c)){
                if(!st.isEmpty() && st.peek() == bracket.get(c)){
                     st.pop(); 
                }
                else{
                    return false;
                }        
              }
              else{
                st.push(c); 
              }
        }
       if(st.isEmpty()){
        return true; 
       } 
       return false;
    }
}
