class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] cells = new boolean[10][10];
        boolean[][] rows = new boolean[9][10];
        boolean[][] cols = new boolean[9][10];
    
    int n = board.length, m = board[0].length;

    for(int i =0; i < n; i++){
        for(int j = 0; j < m; j++){
            char c = board[i][j];
            if(c == '.') continue;
            int num = Integer.parseInt("" + c);
if(rows[i][num]) return false;
rows[i][num] = true;

if(cols[j][num]) return false;
cols[j][num] = true;

int boxIdx = (i / 3) * 3 + (j / 3);
if(cells[boxIdx][num]) return false;
cells[boxIdx][num ] = true;

        }
    }

return true;    
    }
}
