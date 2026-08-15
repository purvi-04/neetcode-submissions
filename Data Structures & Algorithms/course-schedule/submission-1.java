class Solution {
    public boolean canFinish(int numCourses, int[][] pre) 
    {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++)
        adj.add(new ArrayList<>());
        boolean[] cantake=new boolean[numCourses];
        for(int i=0;i<pre.length;i++)
        {
            adj.get(pre[i][0]).add(pre[i][1]);
        }
        for(int i=0;i<numCourses;i++)
        {
            boolean[] visited=new boolean[numCourses];
            if (!cantake[i] && !check(i, adj, visited, cantake)) 
            {
                return false;
            }
            else
            cantake[i]=true;

        }
        for(int i=0;i<numCourses;i++)
        {
            if(!cantake[i])
            return false;
        }
        return true;
    }
    public boolean check(int i,List<List<Integer>> adj,boolean[] visited,boolean[] cantake)
    {
        if(visited[i])
        return false;
        visited[i]=true;
        for(int need:adj.get(i))
        {
            if(cantake[need])
            return true;
            if(check(need,adj,visited,cantake))
            return true;
            else
            return false;
        }
        return true;
    }
}
