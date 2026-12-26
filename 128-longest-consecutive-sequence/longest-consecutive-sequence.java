// class Solution {
//     public int longestConsecutive(int[] nums) {
//        Arrays.sort(nums);
//        int len=1;
//        int max=0;
       
//        for(int x=0;x<nums.length-1;x++)
//        {
//           if(nums[x]+1==nums[x+1])
//           {
//             len++;
//           }
//           else if(nums[x]+1==nums[x+1])
//           {
//             len=1;
//           }
//           if(len>max)
//           {
//             max=len;
//           }
          
//        } 
//        return max;
//     }
// }



class Solution {
    public int longestConsecutive(int[] nums) {
        int max=0;
        HashSet<Integer> set=new HashSet<>();
        for(int x=0;x<nums.length;x++)
        {
            set.add(nums[x]);
        }
        for(int num:set)
        {
            if(set.contains(num-1)==false)
            {
               int current=num;
                int len=0;
                while(set.contains(current)==true)
                {
                    len++;
                    current+=1;
                }
                if(len>max)
                {
                    max=len;
                }
            }
        }
        return max;
    }
}
