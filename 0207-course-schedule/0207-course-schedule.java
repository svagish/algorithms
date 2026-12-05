class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
        int[] indegree = new int[n];
        ArrayList[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int[] p : prerequisites) {
            graph[p[1]].add(p[0]);
            indegree[p[0]]++;
        }
        
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) dq.offer(i);
        } 
        
        int coursesTaken = 0;
                
        while (!dq.isEmpty()) {
            int src = dq.poll();
            List<Integer> nbrList = graph[src];
            for (int nbr : nbrList) {
                indegree[nbr]--;
                if (indegree[nbr] == 0) dq.offer(nbr);
            }
            coursesTaken++;
        }

        return coursesTaken == n; 
    }
}