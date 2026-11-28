class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        int a=0;
      for(int x=0;x<k;x++)
      {
        sum+=nums[x];
      }
      double max=sum;
        for(int x=k;x<nums.length;x++)
        {
            sum+=nums[x];
            sum=sum-nums[a];
            if(sum>max)
            {
                max=sum;
            }
            a++;
        }
        return max/k;
    }
}