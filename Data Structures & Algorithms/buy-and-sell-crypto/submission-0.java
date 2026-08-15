class Solution {
    public int maxProfit(int[] prices) 
    {
        int l=prices.length;
        int smallest=prices[0];
        int prof=0;
        for(int i=1;i<l;i++)
        {
            prof=Math.max(prof,prices[i]-smallest);
            smallest=Math.min(smallest,prices[i]);
        }
        return prof;
    }
}
