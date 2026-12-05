class Solution {
    public int[] findOrder(int n, int[][] prerequisites) {
        int[] res = new int[n];
        int[] indegree = new int[n];
        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<Integer>();
        
        for (int[] pre : prerequisites) {
            int u = pre[1];
            int v = pre[0];
            graph[u].add(v);
            indegree[v]++;
        }

        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) dq.offer(i);
        }

        int i = 0;
        int count = 0;
        while (!dq.isEmpty()) {
            int src = dq.poll();
            for (int nbr : graph[src]) {
                indegree[nbr]--;
                if (indegree[nbr] == 0) dq.offer(nbr);
            }
            count++;
            res[i++] = src;
        }

        return count == n ? res : new int[]{};
    }
}