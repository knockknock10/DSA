class Solution {
    public int climbStairs(int n) {
        // int[] dp = new int[n+1];
        // return cs(n,dp);
        int[] dp = new int[n+1];
        dp[0] = 1;
        for(int i=1;i<=n;i++){
            if(i==1) dp[i] = dp[i-1];
            else{
                dp[i] = dp[i-1]+dp[i-2];
            }
        }
        return dp[n];
    }
    // private int cs(int n , int[] dp){
    //     if(n<=0 || n==1) return 1;
    //     if(dp[n]!=0)return dp[n];
    //     dp[n] = cs(n-1,dp)+cs(n-2,dp);
    //     return dp[n];
    // }
}
