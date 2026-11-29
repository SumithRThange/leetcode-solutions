class Solution {
    class Pair{
        int row, col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[][] vis = new int [m][n], dist = new int[m][n];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j] == 0){
                    vis[i][j] = 1;
                    q.add(new Pair(i, j));
                }
            }
        }
        int dr[] = {-1, 1, 0, 0};
        int dc[] = {0, 0, -1, 1};
        while(!q.isEmpty()){
            Pair curr = q.poll();
            for(int k=0;k<4;k++){
                int nr = curr.row + dr[k];
                int nc = curr.col + dc[k];

                if(nc >= 0 && nc < n && nr >= 0 && nr < m && vis[nr][nc] == 0){
                    vis[nr][nc] = 1;
                    dist[nr][nc] = dist[curr.row][curr.col]+1;
                    q.add(new Pair(nr, nc));
                }
            }
        }
        return dist;
    }
}