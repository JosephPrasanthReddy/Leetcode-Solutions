class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int[] dp=new int[n];
        for(int i=0;i<n;i++)
        {
            dp[i]=matrix[0][i];
        }
        for(int i=0;i<n-1;i++)
        {
            int x[]=new int[n];
            for(int j=0;j<n;j++)
            {
                if(j==0)
                {
                    x[j]=matrix[i+1][j]+Math.min(dp[j],dp[j+1]);
                }
                else if(j==n-1)
                {
                    x[j]=matrix[i+1][j]+Math.min(dp[j],dp[j-1]);
                }
                else
                {
                    x[j]=matrix[i+1][j]+Math.min(dp[j],Math.min(dp[j-1],dp[j+1]));
                }
            }
            dp=x;
        }
        int ans=Integer.MAX_VALUE;
        for(int i:dp)
        {
            ans=Math.min(ans,i);
        }
        return ans;
    }
}