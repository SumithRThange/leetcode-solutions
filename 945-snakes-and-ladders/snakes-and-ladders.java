class Solution {
    class Pair{
        int row, col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    public int snakesAndLadders(int[][] board) {
        int n = board.length, steps = 0;
        boolean[][] visited = new boolean[n][n];
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        visited[n-1][0] = true;
        while(!q.isEmpty()){
            int queueSize = q.size();
            for(int i=0;i<queueSize;i++){
                int queueEle = q.poll();
                if(queueEle == n*n){
                    return steps;
                } for (int x = 1; x <= 6; x++){
                    if(queueEle + x > n*n){
                        break;
                    } int value = x+queueEle;
                    Pair coordinates = getCoordinated(value, n);
                    int row = coordinates.row;
                    int col = coordinates.col;
                    int destination = board[row][col] == -1 ? value : board[row][col];
                    if(visited[row][col]) continue;
                    visited[row][col] = true;
                    q.add(destination);
                }
            }
            steps++;
        }
        return -1;
    }

    private Pair getCoordinated(int value, int size){
        int rowFromBottom = (value-1)/size;
        int col = (value-1)%size;
        int row = size-1-rowFromBottom;
        if(rowFromBottom%2 == 1){
            col = size-1-col;
        }
        return new Pair(row, col);
    }
}