class Solution {
    public int maxProfit(int[] prices, int fee) {
        int len=prices.length;
        if (len==1) return 0;
        int l=0,r=1;
        int sum=0;
        while(l<=r && r<len){
            if(prices[r]<=prices[l]){
                l=r;
                r++;
            } else if(prices[r]-prices[l]>fee){
                sum+=prices[r]-prices[l]-fee;
                prices[r] -= fee;
                l=r;
                r++;
            }else{
                r++;
            }
        }
        return sum;
    }
}