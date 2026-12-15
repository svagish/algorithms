class Solution {    
    int m;
    int n;
    boolean[][] vis;
    int[][] land;
    int[][] dir;

    public int[] rec(int i, int j) {
        vis[i][j] = true;
        int[] myAns = {i, j};
        
        for (int d = 0; d < dir.length; d++) {
            int nbr_i = i + dir[d][0];
            int nbr_j = j + dir[d][1];

            if (nbr_i >= 0 && nbr_j >= 0 && nbr_i < m && nbr_j < n 
                && !vis[nbr_i][nbr_j] && land[nbr_i][nbr_j] == 1) {    
                int[] recAns = rec(nbr_i, nbr_j); 
                if (recAns[0]+recAns[1] > myAns[0]+myAns[1]) {
                    myAns = recAns;
                }
            }
        }

        return myAns;
    }

    public int[][] findFarmland(int[][] land) {
        this.m = land.length;
        this.n = land[0].length;
        this.vis = new boolean[m][n];
        this.land = land;
        this.dir = new int[][]{{-1,0}, {0,-1}, {1,0}, {0,1}};
        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!vis[i][j] && land[i][j] == 1) {
                    int[] bottomRight = rec(i, j);
                    list.add(new int[]{i, j, bottomRight[0], bottomRight[1]});
                }
            }
        }

        int[][] ans = new int[list.size()][];
        for (int i = 0; i < ans.length; i++) ans[i] = list.get(i); 

        return ans;
    }
}