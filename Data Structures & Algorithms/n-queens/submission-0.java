class Solution {
    List<List<String>> res = new ArrayList<>(); 
    int[] upperDiag;
    int[] lowerDiag; 
    int[] side; 
    List<StringBuilder> board =  new ArrayList<>(); 
  public List<List<String>> solveNQueens(int n) {
		upperDiag = new int[2 * n - 1];
		lowerDiag = new int[2 * n - 1];
		side = new int[n];

		for (int i = 0; i < n; i++) {
			StringBuilder sb = new StringBuilder("");
			for (int j = 0; j < n; j++) {
				sb.append(".");
			}
			board.add(sb);
		}
		find(0, n);
		return res;

	}

	public boolean isSafe(int row, int col, int n) {
		if (upperDiag[n - 1 + row - col] == 1)
			return false;
		if (lowerDiag[row + col] == 1)
			return false;
		if (side[row] == 1)
			return false;
		return true;
	}

	public void find(int col, int n) {
		if (col == n) {
			List<String> rows = new ArrayList<>();
			for (int i = 0; i < n; i++) {
				rows.add(board.get(i).toString());
			}
			res.add(rows);
			return;
		}
		for (int row = 0; row < n; row++) {
			if (isSafe(row, col, n)) {
				board.get(row).replace(col, col + 1, "Q");
				upperDiag[n - 1 + row - col] = 1;
				lowerDiag[row + col] = 1;
				side[row] = 1;
				find(col + 1, n);
				board.get(row).replace(col, col + 1, ".");
				upperDiag[n - 1 + row - col] = 0;
				lowerDiag[row + col] = 0;
				side[row] = 0;
			}
		}
	}

}
