class Solution {
    public int findMin(int[] nums) 
    {
        int l=0;
        int r= nums.length-1;
        int mid=0;
        while(l<r)
        {
            mid=(l+r)/2;
            if(nums[l]>nums[mid])
            r=mid;
            else if(nums[r]<nums[mid])
            l=mid+1;
            else
            return nums[l];
        }
        return nums[l];
    }
}
