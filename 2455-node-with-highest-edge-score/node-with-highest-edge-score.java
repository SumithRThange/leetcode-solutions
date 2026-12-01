class Solution {
    public int edgeScore(int[] edges) {
        int n = edges.length;
        long[] weights = new long[n];
        Arrays.fill(weights, 0);
        for(int i=0;i<n;i++){
            weights[edges[i]] += i;
        }
        int max = 0;
        for(int i=1;i<n;i++){
            if(weights[max] < weights[i])
            max = i;
        }
        return max;
    }
}