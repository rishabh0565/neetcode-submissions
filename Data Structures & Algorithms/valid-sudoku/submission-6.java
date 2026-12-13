class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer,List<Character>> rows = new HashMap<>(); 
        HashMap<Integer,List<Character>> cols = new HashMap<>(); 
        HashMap<String,List<Character>> boxes = new HashMap<>(); 
        
        for(int row = 0 ; row<board.length; row++){
             for(int col = 0 ; col<board.length; col++){
                if(board[row][col] == '.')
                   continue; 
                char value = board[row][col]; 
                String idx = (row/3)+","+(col/3);  

                if(!rows.computeIfAbsent(row,v -> new ArrayList<>()).contains(value) &&
                !cols.computeIfAbsent(col,v -> new ArrayList<>()).contains(value) && 
                !boxes.computeIfAbsent(idx,v -> new ArrayList<>()).contains(value) )  {
                     rows.get(row).add(value); 
                      cols.get(col).add(value); 
                       boxes.get(idx).add(value); 
                }
                else
                return false; 
            
            }
        }
        return true; 

    }
}
