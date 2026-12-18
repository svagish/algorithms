class Solution {
    long[] prefixNums;
    long[] prefixCost;
    int n;
    int k;
    
    // O(n^3) loop of n for each recursive state (l * i * n)
    public long rec_01(int l, int i) {
        if (l >= n) return 0;
        
        long best = Long.MAX_VALUE;
        for (int r = l; r < n; r++) {
            long currSubarrCost = (prefixNums[r] + k*i) * (prefixCost[r] - (l > 0 ? prefixCost[l-1] : 0));
            best = Math.min(best, currSubarrCost + rec_01(r+1, i+1));
        }

        return best;
    }

    // O(n^2) broke down formula to eliminate i from it
    public long rec_02(int l, long[] dp) {
        if (l >= n) return 0;
        if (dp[l] != 0) return dp[l];

        long best = Long.MAX_VALUE;
        for (int r = l; r < n; r++) {
            long currSubarrCost = (prefixNums[r] * (prefixCost[r]-(l > 0 ? prefixCost[l-1] : 0))) +
                                 (k * (prefixCost[n-1] - (l > 0 ? prefixCost[l-1] : 0)));
            best = Math.min(best, currSubarrCost + rec_02(r+1, dp));
        }

        return dp[l] = best;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        this.n = nums.length;
        this.prefixNums = new long[n];
        this.prefixCost = new long[n];
        this.k = k;

        prefixNums[0] = nums[0];
        prefixCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i-1] + nums[i];
            prefixCost[i] = prefixCost[i-1] + cost[i];
        }

        return rec_02(0, new long[n]);
    }
}