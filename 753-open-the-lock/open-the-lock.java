class Solution {
    public int openLock(String[] deadends, String target) {
        int steps = 0;
        Set<String> seen = new HashSet<>(Arrays.asList(deadends));
        Queue<String> q = new LinkedList<>();
        if(seen.contains("0000")) return -1;
        q.add("0000");
        seen.add("0000");
        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0;k<size;k++){
                String curr = q.poll();
                if(curr.equals(target)) return steps;
                for(int i=0;i<4;i++){
                    for(int d : new int[] {1, 9}){
                    char[] c = curr.toCharArray();
                    c[i] = (char) ('0' + (c[i] - '0' + d)%10);
                    String newString = new String(c);
                    if(seen.add(newString))
                    q.offer(newString);
                }
                }
            }
            steps++;
        }
        return -1;
    }
}