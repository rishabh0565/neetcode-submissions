class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>(); 
        HashMap<Character, Character> map = new HashMap<>();
        map.put('}' , '{'); 
        map.put(']' , '['); 
        map.put(')' , '('); 
        for(char c : s.toCharArray()){
            
                  if(map.containsKey(c) &&  stack.isEmpty()){
                     return false;
                  }
                  else if( map.containsKey(c)){
                      char pop = stack.pop();
                      if(map.get(c) != pop){
                         return false;
                      }  
                  }
                  else {
                    stack.push(c); 
                  }

             }
        return stack.isEmpty(); 
    }
}
