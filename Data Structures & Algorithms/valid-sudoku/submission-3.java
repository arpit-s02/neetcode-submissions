class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] seenInRow = new int[9];
        int[] seenInCol = new int[9];
        int[] seenInBox = new int[9];

        for(int row = 0; row < 9; row++) {
            for(int col = 0; col < 9; col++) {
                if(board[row][col] == '.') continue;

                int digitIndex = board[row][col] - '1';
                int boxIndex = ((row/3) * 3) + col/3;

                if(
                    (seenInRow[row] & (1 << digitIndex)) != 0 ||
                    (seenInCol[col] & (1 << digitIndex)) != 0 ||
                    (seenInBox[boxIndex] & (1 << digitIndex)) != 0
                ) {
                    return false;
                }

                seenInRow[row] = seenInRow[row] | (1 << digitIndex);
                seenInCol[col] = seenInCol[col] | (1 << digitIndex);
                seenInBox[boxIndex] = seenInBox[boxIndex] | (1 << digitIndex);
            }
        }

        return true;
    }
}
