class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int row = 0; row < 9; row++) {
            Set<Character> seen = new HashSet<>();
            for(int col = 0; col < 9; col++) {
                if(board[row][col] == '.') {
                    continue;
                }

                if(seen.contains(board[row][col])) {
                    return false;
                }

                seen.add(board[row][col]);
            }
        }

        for(int col = 0; col < 9; col++) {
            Set<Character> seen = new HashSet<>();
            for(int row = 0; row < 9; row++) {
                if(board[row][col] == '.') {
                    continue;
                }

                if(seen.contains(board[row][col])) {
                    return false;
                }

                seen.add(board[row][col]);
            }
        }

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                int startRow = i * 3;
                int endRow = startRow + 3;
                int startCol = j * 3;
                int endCol = startCol + 3;

                Set<Character> seen = new HashSet<>();

                for(int row = startRow; row < endRow; row++) {
                    for(int col = startCol; col < endCol; col++) {
                        if(board[row][col] == '.') {
                            continue;
                        }

                        if(seen.contains(board[row][col])) {
                            return false;
                        }

                        seen.add(board[row][col]);
                    }
                }
            }
        }

        return true;
    }
}
