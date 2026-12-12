class Solution {
    public int longestOnes(int[] nums, int k) {
        int len = nums.length;
        int m = 0;
        int l = 0, r = 0;
        int z=0;
        for (r = 0; r < len; r++) {
            if (nums[r] == 0)
                z++;
            if (z > k) {
                while (z > k) { // window invalid → drop from left
                    if (nums[l] == 0)
                        z--;
                    l++;
                }
            }
            m=Math.max(m,r-l+1);
        }
        return m;
    }
}