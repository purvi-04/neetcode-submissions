class Solution {
    public int longestConsecutive(int[] nums) 
    {
        HashSet<Integer> set= new HashSet<>();
        for(int n:nums)
        {
            set.add(n);
        }
        int len=0;
        int max=0;
        for(int n:nums)
        {
            len=0;
            if(!set.contains(n-1))
            {
                len=1;
                while(set.contains(n+1))
                {
                    len++;
                    n++;
                }
            }
            max=Math.max(max,len);
        }
        return max;
    }
}
