class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int p2=0;
        int p1=0;
        for(int i=1;i<nums.length;i++)
        {
            int c=Math.max(p2+nums[i],p1);
            p2=p1;
            p1=c;
        }
        int pp2=0;
        int pp1=0;
        for(int i=0;i<nums.length-1;i++)
        {
            int c=Math.max(pp2+nums[i],pp1);
            pp2=pp1;
            pp1=c;
        }
        return Math.max(p1,pp1);
    }
}