class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int start=-1;
        int sumc=0;
        int sumg=0;
        if(gas.length==1)
        {
            if(gas[0]>=cost[0])
            {
                return 0;
            }
            else
            {
                return -1;
            }
        }
         for(int x=0;x<gas.length;x++)
       {
        sumg+=gas[x];
        sumc+=cost[x];
        
       }
       if(sumc>sumg)
       {
        return-1;
       }
       for(int x=0;x<gas.length;x++)
       {

        if(gas[x]>=cost[x])
        {
           int gsum=gas[x];
           int csum=cost[x];
           int a=x+1;
        //     if(x!=cost.length-1&&gas[x+1]+gas[x]>=cost[x]+cost[x+1])
        //     {
        //        start=x;
        //    break;
        //     }
        //     if(x==cost.length-1&&gas[0]+gas[x]>=cost[x]+cost[0])
        //     {
        //          start=x;
        //    break;
        //     }
        while(gsum>csum && a!=x )
        {
            if(a==gas.length)
            {
                a=0;
            }
            if(x!=0 && a==x-1)
            {
                start=x;
                break;
            }
            else if(x==0 && a==cost.length-1)
            {
                start=x;
                break;
            }
            gsum+=gas[a];
            csum+=cost[a];
            a++;
        }
           
        }
       }
       return start;
       
        
    }
}