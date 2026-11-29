class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length, n = grid[0].length, count = 0;
        for(int i=0;i<m;i++){
            gridCorner1To0(grid, i, 0);
            gridCorner1To0(grid, i, n-1);
        }for (int j=0;j<n;j++){
            gridCorner1To0(grid, 0, j);
            gridCorner1To0(grid, m-1, j);
        } for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == 1){
                    count++;
                }
            }
        }
        return count;
    }
    private void gridCorner1To0(int[][] grid, int row, int col){
        int m = grid.length, n = grid[0].length;
        if(row < 0 || row >= m || col < 0 || col >= n || grid[row][col] == 0)
        return;
        grid[row][col] = 0;
        gridCorner1To0(grid, row+1, col);
        gridCorner1To0(grid, row-1, col);
        gridCorner1To0(grid, row, col+1);
        gridCorner1To0(grid, row, col-1);
    }
}