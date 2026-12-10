class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] map = new int[(int)1e6+1];
        for (int i = 0; i < nums.length; i++) map[nums[i]] = i;
        
        for (int[] opr : operations) {
            int idx = map[opr[0]];
            nums[idx] = opr[1];
            map[opr[1]] = idx;
        }

        return nums;
    }
}