class Solution {
    public boolean canJump(int[] nums) {
        int maxjump=0;
        int reach=0;
        // if(nums.length==1)
        // {
        //     return true;
        // }
       for(int x=0;x<nums.length;x++)
       {
        reach=x+nums[x];
        if(reach>maxjump)
        {
            maxjump=reach;
        }
        if(maxjump>=nums.length-1)
        {
            return true;
        }
        if(x>=maxjump)
        {
            return false;
        }
        
       }
       return false;
    }
}