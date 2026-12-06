class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, int[]> degrees = new HashMap<>();              // [0] = indegree, [1] = outdegree
        Map<Integer, ArrayList<Integer>> graph = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            degrees.computeIfAbsent(u, k -> new int[2])[1]++;
            degrees.computeIfAbsent(v, k -> new int[2])[0]++;
            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        }

        int start = pairs[0][0];                                    
        for (Map.Entry<Integer, int[]> e : degrees.entrySet()) {
            if (e.getValue()[1] - e.getValue()[0] == 1) { 
                start = e.getKey(); 
                break; 
            }
        }

        // Hierholzer
        ArrayList<Integer> path = new ArrayList<>();
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.peek();
            ArrayList<Integer> out = graph.get(u);
            if (out != null && !out.isEmpty()) {
                int v = out.remove(out.size() - 1);                 
                stack.push(v);
            } else {
                path.add(stack.pop());                              
            }
        }
        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
}