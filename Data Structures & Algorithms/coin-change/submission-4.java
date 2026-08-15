class Solution 
{
    public int coinChange(int[] coins, int amount) 
    {
        int[] max=new int[amount+1];
        Arrays.fill(max,amount+1);
        max[0]=0;
        for(int i=1;i<=amount;i++)
        {
            for(int j=0;j<coins.length;j++)
            {
                if(coins[j]<=i)
                {
                    max[i]=Math.min(max[i],max[i-coins[j]]+1);
                }
            }
        }
        if(max[amount]>amount)
        return -1;
        else
        return max[amount];
    }
}