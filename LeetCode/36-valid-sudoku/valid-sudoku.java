class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> set = new HashSet<>();
        for(int row = 0;row<9;row++){
            for(int col = 0;col<9;col++){
                char value = board[row][col];
                if (value == '.') continue;
                int box = (row/3) * 3 + (col/3);
                if(!set.add(value + " in row " + row) ||
                   !set.add(value + " in col " + col) ||
                   !set.add(value + " in box" + box))
                    return false;
            }
        }
        return true;
    }
}