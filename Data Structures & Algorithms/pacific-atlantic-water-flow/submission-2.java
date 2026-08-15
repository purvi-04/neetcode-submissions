class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) 
    {
        int l=heights.length;
        int b=heights[0].length;
        List<List<Integer>> ans= new ArrayList<>();
        for(int i=0;i<heights.length;i++)
        {
            for(int j=0;j<heights[0].length;j++)
            {
                boolean[][] vp=new boolean[l][b];
                boolean[][] va=new boolean[l][b];
                if(pacific(heights,i,j,vp) && atlantic(heights,i,j,va))
                {
                    List<Integer> row= new ArrayList<>();
                    row.add(i);
                    row.add(j);
                    ans.add(row);
                }
            }
        }
        return ans;
    }
    public boolean pacific(int[][] heights, int i, int j,boolean[][] v)
    {
        int l=heights.length;
        int b=heights[0].length;
        if(v[i][j])
        return false;
        if(i==0|| j==0)
        return true;
        v[i][j]=true;
        if(i-1>=0 && heights[i-1][j]<=heights[i][j] && pacific(heights,i-1,j,v))
        {
            return true;
        }
        if(i+1<l && heights[i+1][j]<=heights[i][j] && pacific(heights,i+1,j,v))
        {
            return true;
        }
        if(j-1>=0 && heights[i][j-1]<=heights[i][j] && pacific(heights,i,j-1,v))
        {
            return true;
        }
        if(j+1<b && heights[i][j+1]<=heights[i][j] && pacific(heights,i,j+1,v))
        {
            return true;
        }
        return false;
    }
    public boolean atlantic(int[][] heights, int i, int j,boolean[][] v)
    {
        int l=heights.length;
        int b=heights[0].length;
        if(v[i][j])
        return false;
        if(i==l-1|| j==b-1)
        return true;
        v[i][j]=true;
        if(i-1>=0 && heights[i-1][j]<=heights[i][j] && atlantic(heights,i-1,j,v))
        {
            return true;
        }
        if(i+1<l && heights[i+1][j]<=heights[i][j] && atlantic(heights,i+1,j,v))
        {
            return true;
        }
        if(j-1>=0 && heights[i][j-1]<=heights[i][j] && atlantic(heights,i,j-1,v))
        {
            return true;
        }
        if(j+1<b && heights[i][j+1]<=heights[i][j] && atlantic(heights,i,j+1,v))
        {
            return true;
        }
        return false;
    }
}
