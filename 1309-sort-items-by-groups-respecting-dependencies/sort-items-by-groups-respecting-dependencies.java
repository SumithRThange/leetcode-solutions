class Solution {

    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree, int n) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int curr = q.poll();
            result.add(curr);

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        if (result.size() != n) {
            return new ArrayList<>();
        }

        return result;
    }

    public int[] sortItems(
        int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Topological sort items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Put items into their respective groups
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupItems.get(group[item]).add(item);
        }

        // Construct final answer
        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            for (int item : groupItems.get(g)) {
                ans[index++] = item;
            }
        }

        return ans;
    }
}