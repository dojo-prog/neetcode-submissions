class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int row = 0; row < 9; row++) {
            Set<Character> seen = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                char cur =  board[row][i];

                if (cur == '.') continue;
                if (seen.contains(cur)) return false; 

                seen.add(cur);
            }
        }

        for (int col = 0; col < 9; col++) {
            Set<Character> seen = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                char cur = board[i][col];

                if (cur == '.') continue; 
                if (seen.contains(cur)) return false; 

                seen.add(cur);
            }
        }

        for (int square = 0; square < 9; square++) {
            Set<Character> seen = new HashSet<>();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int row = (square / 3) * 3 + i; 
                    int col = (square % 3) * 3 + j; 

                    char cur = board[row][col];

                    if (cur == '.') continue; 
                    if (seen.contains(cur)) return false; 

                    seen.add(cur);
                }
            }
        }
        return true; 
    }
}
