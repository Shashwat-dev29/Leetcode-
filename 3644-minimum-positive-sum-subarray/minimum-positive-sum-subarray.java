// class Solution {
//     public int minimumSumSubarray(List<Integer> nums, int l, int r) {
//         int sum=0;
//      for(int x=0;x<l;x++)
//      {
//         sum+=nums.get(x);
//      }   
//      int re=l;
//      int le=0;
//      int min=sum;
//      if(min<=0)
//      {
//         min=-1;
//      }
//      while(re<nums.size())
//      {
//         if(re-le<r)
//         {
//             sum+=nums.get(re);
//             if((sum<min ||min==-1)&&sum>0)
//                {
//                 min=sum;
//                }
//                re++;
//         }
//         else if(re-le==r)
//         {
//             while(re-le>l)
//             {
//                sum=sum-nums.get(le);
//                le++;
//                if((sum<min ||min==-1)&&sum>0)
//                {
//                 min=sum;
//                }
//             }
//         }
//      }
//      if(min<0)
//      {
//         return -1;
//      }
//      return min;
//     }
// }




class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int min = Integer.MAX_VALUE;

        // Run a pure sliding window for every valid window size from l to r
        for (int windowSize = l; windowSize <= r; windowSize++) {
            int sum = 0;

            // 1. Build the initial window of length 'windowSize'
            for (int i = 0; i < windowSize; i++) {
                sum += nums.get(i);
            }
            if (sum > 0) {
                min = Math.min(min, sum);
            }

            // 2. Slide the window one element at a time across the array
            int le = 0;
            for (int re = windowSize; re < n; re++) {
                sum += nums.get(re) - nums.get(le);
                le++;

                if (sum > 0) {
                    min = Math.min(min, sum);
                }
            }
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }
}
