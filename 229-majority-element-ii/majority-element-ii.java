class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>list=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x=0;x<nums.length;x++)
        {
            map.put(nums[x],map.getOrDefault(nums[x],0)+1);
        }
        for(int keys:map.keySet())
        {
            int len=(int)Math.ceil(nums.length/3);
            if(map.get(keys)>len)
            {
                list.add(keys);
            }
        }
        return list;
    }
}