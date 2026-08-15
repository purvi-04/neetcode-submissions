class Solution 
{
    public int trap(int[] height) 
    {
        int l=height.length;
        int[] left=new int[l];
        int[] right=new int[l];
        int sum=0;
        left[0]=0;
        for(int i=1;i<l;i++)
        {
            if(height[i-1]>left[i-1])
            left[i]=height[i-1];
            else
            left[i]=left[i-1];
        }
        right[l-1]=0;
        for(int i=l-2;i>=0;i--)
        {
            if(height[i+1]>right[i+1])
            right[i]=height[i+1];
            else
            right[i]=right[i+1];
        }
        for(int i=0;i<l;i++)
        {
            int val=Math.min(right[i],left[i])-height[i];
            if(val>0)
            sum+=val;
        }
        return sum;
    }
}