class Solution {
    private int solve(int i, int n, int[] days, int[] costs, int[] mincost){
        if(i >= n) return 0;
        if(mincost[i] != -1) return mincost[i];
        int cost1 = costs[0] + solve(i+1, n, days, costs, mincost);
        int j = i, maxdays = days[i] + 7;
        while(j<n && days[j] < maxdays){
            j++;
        }
        int cost2 = costs[1] + solve(j, n, days, costs, mincost);
        j=i; maxdays = days[i] + 30;
        while(j<n && days[j] < maxdays){
            j++;
        }
        int cost3 = costs[2] + solve(j, n, days, costs, mincost);
        return mincost[i] = Math.min(cost1, Math.min(cost2, cost3));
    }
    public int mincostTickets(int[] days, int[] costs) {
        int n = days.length;
        int[] mincost = new int[n+1];
        Arrays.fill(mincost, -1);
        return solve(0, n, days, costs, mincost);
    }
}