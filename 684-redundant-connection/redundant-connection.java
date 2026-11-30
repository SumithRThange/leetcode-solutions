class Solution {
    int[] parent, rank;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n+1];
        rank = new int[n+1];
        for(int i=1;i<n;i++){
            parent[i] = i;
            rank[i] = 0;
        }
        for(int[] edge : edges){
            int x = edge[0];
            int y = edge[1];
            int px = findParent(x);
            int py = findParent(y);
            if(px == py)
            return edge;
            if(rank[px] > rank[py]){
                parent[py] = px;
                rank[px] += rank[py];
            } else {
                parent[px] = py;
                rank[py] += rank[px];
            }
        }
        return new int[0];
    }
    private int findParent(int node){
        if(node == parent[node]){
            return node;
        }
        return parent[node] = findParent(parent[node]);
    }
}