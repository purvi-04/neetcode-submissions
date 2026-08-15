class Solution 
{
    public int numIslands(char[][] grid) 
    {
        int c=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]=='1')
                {
                    c++;
                    dfs(grid,i,j);
                    
                }
            }
        }
        return c;
    }
    public void dfs(char[][] grid, int i, int j)
    {
        int l=grid.length;
        int b=grid[0].length;
        grid[i][j]=0;
        if(i-1>=0 && grid[i-1][j]=='1')
        dfs(grid,i-1,j);
        if(i+1<l && grid[i+1][j]=='1')
        dfs(grid,i+1,j);
        if(j-1>=0 && grid[i][j-1]=='1')
        dfs(grid,i,j-1);
        if(j+1<b && grid[i][j+1]=='1')
        dfs(grid,i,j+1);
        return;
    }
}