class Solution {
    public int countComponents(int n, int[][] edges) 
    {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        adj.add(new ArrayList<>());
        for(int i=0;i<edges.length;i++)
        {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        boolean[] visited=new boolean[n];
        int c=0;
        for(int i=0;i<n;i++)
        {
            if(!visited[i])
            {
                bfs(visited,i,adj);
                c++;
            }
        }
        return c;
    }
    public void bfs(boolean[] visited, int i, List<List<Integer>> adj)
    {
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        while(!q.isEmpty())
        {
            int n=q.poll();
            if(visited[n])
            continue;
            visited[n]=true;
            for(int neigh: adj.get(n))
            {
                q.add(neigh);
            }
        }
        return;
    }
}
