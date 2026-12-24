class Solution {
    public int climbStairs(int n, int[] costs) {
        int[] dp=new int[n+1];
        for(int i=1;i<n+1;i++)
        {
            int best=dp[i-1]+1;
            if(i>1)
            {
                best=Math.min(best,dp[i-2]+4);
            }
            if(i>2)
            {
                best=Math.min(best,dp[i-3]+9);
            }
            dp[i]=best+costs[i-1];
        }
        return dp[n];
    }
}