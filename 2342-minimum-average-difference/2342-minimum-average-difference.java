class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;

        long curr = 0, best = Long.MAX_VALUE;
        int idx = n - 1;
        for (int i = 0; i < n - 1; i++) {                 
            curr += nums[i];
            long diff = Math.abs(curr / (i + 1) - (total - curr) / (n - i - 1));
            if (diff < best) {
                best = diff;
                idx = i;
                if (best == 0) break;
            }
        }
        return (total / n < best) ? n - 1 : idx;
    }
}