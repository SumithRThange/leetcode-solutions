class Solution {
    public void solve(char[][] board) {
        int m = board.length, n = board[0].length;
        //convert 0s on corners to #
        for(int i=0;i<m;i++){
            boardOto1(board, i, 0);
            boardOto1(board, i, n-1);
        }
        for(int i=0;i<n;i++){
            boardOto1(board, 0, i);
            boardOto1(board, m-1, i);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j] == 'O')
                board[i][j] = 'X';
                else if(board[i][j] == '1')
                board[i][j] = 'O';
            }
        }
    }
    private void boardOto1(char[][] board, int r, int c){
        if(r<0 || c<0 || r>=board.length || c>=board[0].length || board[r][c] != 'O')
        return;
        board[r][c]='1';
        boardOto1(board, r+1, c);
        boardOto1(board, r-1, c);
        boardOto1(board, r, c+1);
        boardOto1(board, r, c-1);
    }
}