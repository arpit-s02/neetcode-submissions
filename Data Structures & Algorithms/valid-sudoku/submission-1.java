class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] seenInRow = new boolean[9][9];
        boolean[][] seenInCol = new boolean[9][9];
        boolean[][] seenInBox = new boolean[9][9];

        for(int row = 0; row < 9; row++) {
            for(int col = 0; col < 9; col++) {
                if (board[row][col] == '.') {
                    continue;
                }

                int digitIndex = board[row][col] - '1';
                int boxIndex = ((row/3) * 3) + col/3;

                if (
                    seenInRow[row][digitIndex] ||
                    seenInCol[col][digitIndex] ||
                    seenInBox[boxIndex][digitIndex]
                ) {
                    return false;
                }

                seenInRow[row][digitIndex] = true;
                seenInCol[col][digitIndex] = true;
                seenInBox[boxIndex][digitIndex] = true;
            }
        }

        return true;
    }
}
