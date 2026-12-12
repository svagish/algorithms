class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0;
        long m2 = 0;
        for (int ele : nums) {
            if (Math.abs(ele) >= m1) {
                m2 = Math.abs(m1);
                m1 = Math.abs(ele);
            }   
            else if (Math.abs(ele) > m2) m2 = Math.abs(ele);
        }
        return Math.abs((long)m1*(long)m2)*(long)1e5;
    }
}