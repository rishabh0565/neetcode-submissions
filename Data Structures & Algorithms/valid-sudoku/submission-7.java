class Solution {
    public boolean isValidSudoku(char[][] board) {
       HashMap<Integer, HashSet<Character>>rows = new HashMap<>(); 
       HashMap<Integer, HashSet<Character>>cols = new HashMap<>(); 
       HashMap<String, HashSet<Character>>boxes = new HashMap<>(); 
       for(int i = 0 ; i<board.length ; i++){
          for(int j = 0 ; j< board[i].length ; j++){
             char c = board[i][j]; 
             if(c!='.'){
               String str   =  i/3 +"," + j/3; 
                if(!rows.computeIfAbsent(i,v -> new HashSet<>()).contains(c) && 
                 !cols.computeIfAbsent(j,v -> new HashSet<>()).contains(c) &&
                  !boxes.computeIfAbsent(str, v-> new HashSet<>()).contains(c) 
                  ){
                      rows.get(i).add(c); 
                      cols.get(j).add(c); 
                      boxes.get(str).add(c); 
                  }
                  else
                  return false; 
             }
          }
       } return true;
    }
}
