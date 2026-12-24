class Solution {
    public int rob(int[] nums) {
        int l=nums.length;
        if(l==1) return nums[0];
        if(l==2) return Math.max(nums[0] ,nums[1]);
        if(l==3) return Math.max(nums[0] + nums[2],nums[1]);
        int a[] =new int[l];
        a[0]=nums[0];
        a[1]=nums[1];
        a[2]=nums[0]+nums[2];
        int max=Math.max(a[2],a[1]);
        for(int i=3;i<l;i++){
            a[i]=nums[i]+Math.max(a[i-2],a[i-3]);
            max=Math.max(max,a[i]);
        }
        return max;
    }
}