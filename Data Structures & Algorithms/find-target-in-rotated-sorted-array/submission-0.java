class Solution {
    public int search(int[] nums, int target) 
    {
        int l=0;
        int r=nums.length-1;
        int mid=0;
        int ll=0;
        while(l<r)
        {
            mid=(l+r)/2;
            if(nums[mid]>nums[r])
            {
                l=mid+1;
            }
            else
            {
                r=mid;
            }
        }
        ll=l;
        l=0;
        r=ll-1;
        int rr=nums.length-1;
        while(l<=r)
        {
            mid=(l+r)/2;
            if(nums[mid]==target)
            return mid;
            else if(nums[mid]<target)
            l=mid+1;
            else
            r=mid-1;
        }
        while(ll<=rr)
        {
            mid=(ll+rr)/2;
            if(nums[mid]==target)
            return mid;
            else if(nums[mid]<target)
            ll=mid+1;
            else
            rr=mid-1;
        }
        return -1;

    }
}
