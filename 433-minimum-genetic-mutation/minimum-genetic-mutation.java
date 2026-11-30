class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        int mutations = 0;
        Set<String> bankSet = new HashSet<>(Arrays.asList(bank));
        Queue<String> q = new LinkedList<>();
        q.add(startGene);

        Set<String> visited = new HashSet<>();
        visited.add(startGene);

        char[] avail = { 'A', 'C', 'G', 'T' };

        while (!q.isEmpty()) {
            int size = q.size();
            for (int j = 0; j < size; j++) {
                String curr = q.poll();
                if (curr.equals(endGene))
                    return mutations;

                for (int i = 0; i < curr.length(); i++) {
                    char[] cur = curr.toCharArray();

                    for (char c : avail) {
                        //if(cur[i] == c) continue;
                        cur[i] = c;
                        String next = new String(cur);
                        if (bankSet.contains(next) && !visited.contains(next)) {
                            q.add(next);
                            visited.add(next);
                        }
                    }
                }
            }
            mutations++;
        }
        return -1;
    }
}