class Solution {
    public class Pair{
        int row, col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    public int snakesAndLadders(int[][] board) {
        int n = board.length, steps = 0;
        boolean[][] vis = new boolean[n][n];
        vis[n-1][0] = true;
        Queue<Integer> q = new LinkedList<>();
        q.offer(1);
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int curr = q.poll();
                if(curr == n*n) return steps;
                for(int dice = 1;dice<=6;dice++){
                    int val = dice + curr;
                    if(val > n*n) break;
                    Pair coordinates = getCoordinates(val, n);
                    int row = coordinates.row;
                    int col = coordinates.col;
                    int destination = board[row][col] == -1 ? val : board[row][col];
                    if(vis[row][col]) continue;
                    q.offer(destination);
                    vis[row][col] = true;
                }
            }
            steps++;
        }
        return -1;
    }
    private Pair getCoordinates(int val, int n){
        int rowfrombottom = (val-1)/n;
        int col = (val-1)%n;
        int row = n-1-rowfrombottom ;
        if(rowfrombottom%2 == 1 )
        col = n - 1 - col;
        return new Pair(row, col);
    }
}