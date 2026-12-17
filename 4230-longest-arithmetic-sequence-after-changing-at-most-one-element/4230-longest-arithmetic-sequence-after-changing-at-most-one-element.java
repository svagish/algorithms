class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int best = 2;
        int currLen = 2;
        // loop to find AP which can always be inc by 1
        for (int i = 2; i < n; i++) {
            int a = nums[i-2];
            int b = nums[i-1];
            int c = nums[i];
            
            if (b-a == c-b) currLen++;
            else currLen = 2;

            best = Math.max(best, Math.min(n, currLen+1));
        }

        // loop to merge AP's
        for (int i = 1; i < n-1; i++) {
            int gap = nums[i+1]-nums[i-1];
            if (gap % 2 != 0) continue; // nums[i+1]-nums[i-1] = 2d, can't be odd
            
            int d = gap/2;
            if (nums[i-1]+d == nums[i]) continue; // no need to merge AP is not broken
             
            // can merge
            // find len of AP ending on left with common diff d 
            int leftApLen = 1;
            for (int j = i-1; j >= 1 && nums[j]-nums[j-1] == d; j--) leftApLen++;
    
            int rightApLen = 1;
            for (int j = i+1; j+1 < n && nums[j+1]-nums[j] == d; j++) rightApLen++;

            best = Math.max(best, leftApLen + 1 + rightApLen);
        }

        return best;
    }
}