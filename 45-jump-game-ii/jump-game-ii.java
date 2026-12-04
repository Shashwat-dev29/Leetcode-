class Solution {
    public int jump(int[] nums) {
        int currentEnd=0;
        int maxdist=0;
        int count=0;
       for(int x=0;x<nums.length-1;x++)
       {
        maxdist=Math.max(maxdist,x+nums[x]);
         if (x > maxdist) {
                return -1;
            }
         if (x == currentEnd) {
                count++;
                currentEnd =maxdist;
                
               
                if (currentEnd >= nums.length - 1) {
                    break;
                }
         }
       } 
       return count;
    }
}