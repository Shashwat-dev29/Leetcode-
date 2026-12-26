class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>map=new HashMap<>();
        List<Integer>list=new ArrayList<>();
        for(int x=0;x<bulbs.size();x++)
        {
            map.put(bulbs.get(x),map.getOrDefault(bulbs.get(x),0)+1);
        }
       for (int bulb : map.keySet()) {
            if(map.get(bulb)%2!=0)
            {
               list.add(bulb);
            }
        }
        Collections.sort(list);
        return list;
    }
}