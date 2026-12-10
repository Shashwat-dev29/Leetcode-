class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x=0;x<nums.length;x++)
        {
            map.put(nums[x],x);
        }
        for(int x=0;x<operations.length;x++)
        {
            if(map.get(operations[x][0])!=null)
            {
            int p=map.get(operations[x][0]);
            nums[p]=operations[x][1];
            map.remove(operations[x][0]);
            map.put(nums[p],p);
            }
        }
        return nums;
    }
}