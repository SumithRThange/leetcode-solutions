class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        int steps = 0;
        char[] possible = {'A', 'C', 'G', 'T'};
        Set<String> seen = new HashSet<>(Arrays.asList(bank));
        Set<String> visited = new HashSet<>();
        if(!seen.contains(endGene)) return -1;
        Queue<String> q = new LinkedList<>();
        q.offer(startGene);
        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0;k<size;k++){
                String curr = q.poll();
                if(curr.equals(endGene)) return steps;
                for(int i=0;i<curr.length();i++){
                    for(char ch : possible){
                        char[] c = curr.toCharArray();
                        c[i] = ch;
                        String newString = new String(c);
                        if(seen.contains(newString) && !visited.contains(newString)){
                            q.offer(newString);
                            visited.add(newString);
                        }
                    }
                }
            }
            steps++;
        }
        return -1;
    }
}