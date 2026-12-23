class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> col = new HashMap<>();
        Map<Integer, Set<Character>> row = new HashMap<>();
        Map<String, Set<Character>> squares = new HashMap<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9;j++) {

                if (board[i][j] == '.') continue;

                String key = (i/3) + "." + (j/3);

                if (col.computeIfAbsent(i, k -> new HashSet<>()).contains(board[i][j])
                        || row.computeIfAbsent(j, k -> new HashSet<>()).contains(board[i][j])
                        || squares.computeIfAbsent(key, k -> new HashSet<>()).contains(board[i][j])){
                    return false;
                }
                col.get(i).add(board[i][j]);
                row.get(j).add(board[i][j]);
                squares.get(key).add(board[i][j]);
            }
        }
        return true;
    }
}
