class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, HashSet<Character>> rows = new HashMap<>(); 
        HashMap<Integer, HashSet<Character>> cols = new HashMap<>(); 
        HashMap<String, HashSet<Character>> daigs = new HashMap<>(); 
        for(int row = 0 ; row< board[1].length ; row++){
             for(int col = 0 ; col<board[1].length ; col++){
                  if(board[row][col] == '.')
                   continue; 
                     String pattern = row/3 + "," + col/3; 
            
                       if((!rows.computeIfAbsent(row, k-> new HashSet<>()).contains(board[row][col])) 
                              &&  (!cols.computeIfAbsent(col, k-> new HashSet<>()).contains(board[row][col] ))
                              && (!daigs.computeIfAbsent(pattern, k-> new HashSet<>()).contains(board[row][col]) )){
                          rows.get(row).add(board[row][col]); 
                          cols.get(col).add(board[row][col]);   
                          daigs.get(pattern).add(board[row][col]); 
                   }
                   else 
                   return false;
             }
             
        } return true;
    }
}
