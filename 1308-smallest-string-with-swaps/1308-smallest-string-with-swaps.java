class Solution {
    int n;
    int[] rank;
    int[] parent;

    public int find(int i) {
        if (i == parent[i]) return i;
        return parent[i] = find(parent[i]);
    }

    public void union(int x, int y) {
        int pX = find(x);
        int pY = find(y);
        if (pX == pY) return;

        int rankX = rank[pX];
        int rankY = rank[pY];

        // same rank make anyone parent, inc rank of parent being made
        if (rankX == rankY) {
            parent[pY] = pX;
            rank[pX]++;
        }
        else if (rankX > rankY) {
            parent[pY] = pX;
        }
        else {
            parent[pX] = pY;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        this.n = s.length();
        this.rank = new int[n];
        this.parent = new int[n];
        for (int i = 0; i < n; i++) this.parent[i] = i;
        
        // group interchangable indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // which index resides in which group
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(find(i), k->new ArrayList<Integer>()).add(i);
        }

        // sort groups
        char[] ans = new char[n];
        for (List<Integer> group : map.values()) {
            int m = group.size();           
            char[] chars = new char[m];
            for (int i = 0; i < m; i++) {
                chars[i] = s.charAt(group.get(i));
            }
            Arrays.sort(chars);
            for (int i = 0; i < m; i++) {
                ans[group.get(i)] = chars[i]; 
            }
        }
        
        return new String(ans);
    }
}