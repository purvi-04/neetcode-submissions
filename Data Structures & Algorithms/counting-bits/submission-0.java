class Solution {
    public int[] countBits(int num) 
    {
        int[] size=new int[num+1];
        for(int i=0;i<=num;i++)
        {
            int n=i;
            int c=0;
            for(int j=0;j<32;j++)
            {
                if((n&1)==1)
                c++;
                n=n>>1;
            }
            size[i]=c;
        }
        return size;
    }
}
