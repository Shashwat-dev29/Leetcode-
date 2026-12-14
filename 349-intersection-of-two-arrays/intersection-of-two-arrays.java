class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer>set=new HashSet<>();
         HashSet<Integer>list=new  HashSet<>();
       for(int x=0;x<nums1.length;x++)
       {
          set.add(nums1[x]);
       } 
       for(int x=0;x<nums2.length;x++)
       {
        if(set.contains(nums2[x]))
        {
            list.add(nums2[x]);
        }
       }
       int ans[]=new int[list.size()];
       int x=0;
       for (int item : list) {
        ans[x]=item;
        x++;
       }
       return ans;
    }
}