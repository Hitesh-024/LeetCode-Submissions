class Solution {
    public int minFallingPathSum(int[][] m) {
        int l=m.length;
        int min=Integer.MAX_VALUE;
        if(l==1) return m[0][0];
        if(l==1) return Math.min(m[0][0]+m[1][0],m[1][1]+m[0][1]);
        int dp[][]=new int[l][l];
        for(int i=0;i<l;i++){
            dp[0][i]=m[0][i];
        }
        for(int i=1;i<l;i++){
            dp[i][0]=m[i][0]+Math.min(dp[i-1][0],dp[i-1][1]);
        }
        for(int i=1;i<l;i++){
            dp[i][l-1]=m[i][l-1]+Math.min(dp[i-1][l-1],dp[i-1][l-2]);
        }
        for(int i=1;i<l;i++){
            for(int j=0;j<l;j++){
                if(j==0)
                     dp[i][0]=m[i][0]+Math.min(dp[i-1][0],dp[i-1][1]);
                else if(j==l-1)
                 dp[i][l-1]=m[i][l-1]+Math.min(dp[i-1][l-1],dp[i-1][l-2]);
                 else
                dp[i][j]=m[i][j]+Math.min(Math.min(dp[i-1][j],dp[i-1][j+1]),dp[i-1][j-1]);
            }
        }
        for(int i=0;i<l;i++){
            min=Math.min(min,dp[l-1][i]);
        }
        return min;
    }
}