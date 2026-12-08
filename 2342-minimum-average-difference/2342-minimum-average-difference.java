class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int idx = n;
        long totalSum = 0;
        for (int ele : nums) totalSum += ele;

        long currSum = 0;
        long best = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            currSum += nums[i];
            long leftAvg = currSum / (long) (i+1);
            long rightAvg = i == n-1 ? 0 : (totalSum-currSum) / (long)(n-i-1);
            long min = Math.abs(leftAvg - rightAvg);

            if (min < best) {
                best = min;
                idx = i;
            } 
        }

        return idx;
    }
}