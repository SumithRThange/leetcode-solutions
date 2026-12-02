class Solution {
    int max = -1;
    boolean[] vis, path;
    List<Integer>[] adj;
    public int longestCycle(int[] edges) {
        int n = edges.length;
        vis = new boolean[n];
        path = new boolean[n];
        adj = new ArrayList[n];
        for(int i=0;i<n;i++){
            adj[i] = new ArrayList<>();
        }
        constgraph(edges, n);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i);
            }
        }
        return max;
    }

    private void constgraph(int[] edges, int n){
        for(int i=0;i<n;i++){
            if(edges[i]!=-1)
            adj[i].add(edges[i]);
        }
    }
    private void dfs(int node){
        vis[node] = true;
        path[node] = true;
        for(int neighbor : adj[node]){
            if(!vis[neighbor]){
                dfs(neighbor);
            } else if(path[neighbor]){
                calcycle(neighbor);
            }
        }
        path[node] = false;
    }
    private void calcycle(int node){
        int curr = node, len = 0;
        do{
            len++;
            curr = adj[curr].get(0);
        } while(curr != node);
        max = Math.max(max, len);
    }
}