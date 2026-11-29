class Solution {
    public int threeSumClosest(int[] nums, int target) {
       int min=0;
       int mindist=Integer.MAX_VALUE;
       Arrays.sort(nums);
       for(int x=0;x<nums.length;x++)
       {
        int a=x+1;
        int b=nums.length-1;
       while(a<b)
       {
        if(nums[a]+nums[b]+nums[x]==target)
        {
            return target;
        }
        else if(nums[a]+nums[b]+nums[x]>target)
        {
            if((nums[a]+nums[b]+nums[x]-target)<mindist)
            {
                min=nums[a]+nums[b]+nums[x];
                mindist=nums[a]+nums[b]+nums[x]-target;
            }
            b--;
        }
        else if(nums[a]+nums[b]+nums[x]<target)
        {
            if((target-(nums[a]+nums[b]+nums[x]))<mindist)
            {
                min=nums[a]+nums[b]+nums[x];
                mindist=target-(nums[a]+nums[b]+nums[x]);
            }
            a++;
        }
       }
       }
       return min;
    }
}