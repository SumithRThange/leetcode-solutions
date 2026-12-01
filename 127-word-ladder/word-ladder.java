class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> visited = new HashSet<>();
        Set<String> word = new HashSet<>(wordList);
        if(!word.contains(endWord)) return 0;
        int steps = 1;
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        visited.add(beginWord);
        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0;k<size;k++){
                String curr = q.poll();
                if(curr.equals(endWord)) return steps;
                for(int i=0;i<curr.length();i++){
                    for(char ch ='a'; ch<='z';ch++){
                        char[] c = curr.toCharArray();
                        c[i] = ch;
                        String newString = new String(c);
                        if(!visited.contains(newString) && word.contains(newString)){
                            q.offer(newString);
                            visited.add(newString);
                        }
                    }
                }
            }
            steps++;
        }
        return 0;
    }
}