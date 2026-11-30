class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> seen = new HashSet<>(Arrays.asList(deadends));
        if(seen.contains("0000")) return -1;
        Queue<String> q = new LinkedList<>();
        q.offer("0000");
        int steps = 0;
        seen.add("0000");
        while(!q.isEmpty()){
            int qSize = q.size();
            for(int j=0;j<qSize;j++){
                String curr = q.poll();
                if(curr.equals(target)){
                    return steps;
                }
                for(int i=0;i<4;i++){
                    for(int d : new int[] {1, 9}){
                        char[] c = curr.toCharArray();
                        c[i] = (char)('0' + (c[i] - '0' + d)%10);
                        String newString = new String(c);
                        if(seen.add(newString)){
                            q.offer(newString);
                        }
                    }
                }
            }
            steps++;
        }
        return -1;
    }
}