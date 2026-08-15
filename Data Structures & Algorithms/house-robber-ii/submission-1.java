class Solution {
    public int rob(int[] nums) 
    {
        int l=nums.length;
        if(l==0)
        return 0;
        if(l==1)
        return nums[0];
        if(l==2)
        return Math.max(nums[0],nums[1]);
        int[] max=new int[l-1];
        max[0]=nums[0];
        max[1]=Math.max(nums[0],nums[1]);        
        for(int i=2;i<l-1;i++)
        {
            max[i]=Math.max(max[i-2]+nums[i],max[i-1]);
        }
        int[] maxx=new int[l-1];
        maxx[0]=nums[1];
        maxx[1]=Math.max(nums[1],nums[2]);        
        for(int i=2;i<l-1;i++)
        {
            maxx[i]=Math.max(maxx[i-2]+nums[i+1],maxx[i-1]);
        }
        return Math.max(maxx[l-2],max[l-2]);
    }
}
