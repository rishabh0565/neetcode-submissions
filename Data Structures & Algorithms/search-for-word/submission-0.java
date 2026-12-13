class Solution {
   	int cols;
	int rows;
	HashSet<String> tracker;

	public boolean exist(char[][] board, String word) {
		cols = board[0].length;
		rows = board.length;
		tracker = new HashSet<>();
		for (int row = 0; row < rows; row++)
			for (int col = 0; col < cols; col++) {
				if (find(board, word, 0, row, col))
					return true;
			}
		return false;
	}

	public boolean find(char[][] board, String word, int i, int row, int col) {
		if (i == word.length()) {
			return true;
		}
		if (row >= rows || col >= cols || row < 0 || col < 0 || word.charAt(i) != board[row][col]
				|| tracker.contains(row + "," + col)) {
			return false;
		}
		tracker.add(row + "," + col);
		boolean left = find(board, word, i + 1, row, col - 1);
		boolean right = find(board, word, i + 1, row, col + 1);
		boolean top = find(board, word, i + 1, row - 1, col);
		boolean bot = find(board, word, i + 1, row + 1, col);
		tracker.remove(row + "," + col);
		return left || right || top || bot;
	}
}
