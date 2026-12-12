class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod=1;
        int prefixprod=1;
        int ans[]=new int[nums.length];
       for(int x=nums.length-1;x>=0;x--)
       {
         ans[x]=prod;
         prod*=nums[x];
       }
       for(int x=0;x<nums.length;x++)
       {
        int temp=nums[x];
        nums[x]=prefixprod*ans[x];
        prefixprod*=temp;
       }
      return nums;
    }
}