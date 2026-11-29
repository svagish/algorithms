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
        // parent not same
        if (pX != pY) {
            int rankX = rank[pX];
            int rankY = rank[pY];
            // same rank make any one parent, inc rank of parent being made
            if (rankX == rankY) {
                parent[pY] = pX;
                rank[pX]++;
            }
            // make pX parent of pY
            else if (rankX > rankY) {
                parent[pY] = pX;
            }
            // make pY parent of pX
            else parent[pX] = pY;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        this.n = n;
        this.rank = new int[n];
        this.parent = new int[n];   
        for (int i = 0; i < n; i++) parent[i] = i;
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int parentU = find(u);
            int parentV = find(v);

            // check if friendship possible if from different groups
            boolean canBeFriends = true;
            if (parentU != parentV) {
                for (int[] restriction : restrictions) {
                    int parentRestU = find(restriction[0]);
                    int parentRestV = find(restriction[1]);

                    if ((parentU == parentRestU && parentV == parentRestV) || (parentU == parentRestV && parentV == parentRestU)) {
                        canBeFriends = false;
                        break;
                    }
                }
            }
            // friendship possible shift to same group
            if (canBeFriends) {
                union(u, v);
            }
            ans[i] = canBeFriends;
        }

        return ans; 
    }
}