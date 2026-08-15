class Solution {
    public int maxArea(int[] heights) 
    {
        int max=0;
        int a=0;
        int b=heights.length-1;
        while(a<b)
        {
            int val=(b-a)*Math.min(heights[a],heights[b]);
            if(max<val)
            max=val;
            if(heights[a]<heights[b])
            a++;
            else
            b--;
        }
        return max;
    }
}
