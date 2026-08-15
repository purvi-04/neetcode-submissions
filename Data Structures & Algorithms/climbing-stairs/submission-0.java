class Solution {
    public int climbStairs(int n) 
    {
        return rec(n,0);
    }
    public int rec(int n,int i)
    {
        if(i==n)
        return 1;
        if(i>n)
        return 0;
        return rec(n,i+1)+rec(n,i+2);
    }
}
