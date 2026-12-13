class Solution {
    public static boolean isValidSudoku(char[][] board) {
	       
		  HashMap<Integer, HashSet<Character>> rows =  new HashMap<Integer, HashSet<Character>>();

		  HashMap<Integer, HashSet<Character>> cols =  new HashMap<Integer, HashSet<Character>>();

		  HashMap<String, HashSet<Character>> square =  new HashMap<String,HashSet<Character>>();

		  for(int i = 0 ; i < board[0].length ; i++) {
			  for(int j = 0 ; j<board.length ; j++) {
				    if(board[i][j] == '.') {
				    	continue; 
				    }
				    else {
				    	  String s = i/3+"_"+ j/3;  
				    	if(rows.computeIfAbsent(i, k->new HashSet<Character>()).contains(board[i][j]) || cols.computeIfAbsent(j, k->new HashSet<Character>()).contains(board[i][j]) || square.computeIfAbsent(s, k->new HashSet<Character>()).contains(board[i][j]) ) {
				    		return false; 
				    	}
				    	rows.get(i).add(board[i][j]); 
				    	cols.get(j).add(board[i][j]); 
				    	square.get(s).add(board[i][j]); 
				    }
			  }
		  }
		  
		  return true; 
	 
	 } 
}
