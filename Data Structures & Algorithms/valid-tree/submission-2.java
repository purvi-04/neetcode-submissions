class Solution {
    public boolean validTree(int n, int[][] edges) 
    {
        List<List<Integer>> adj= new ArrayList<>();
        for(int i=0;i<n;i++)
        adj.add(new ArrayList<>());
        for(int i=0;i<edges.length;i++)
        {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        boolean[] visited= new boolean[n];
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{0,-1});
        while(!q.isEmpty())
        {
            int[] x=q.poll();
            int node=x[0];
            int parent=x[1];
            if(visited[node])
            return false;
            visited[node]=true;
            for(int i: adj.get(node))
            {
                if(i!=parent)
                q.add(new int[]{i,node});
            }
        }
        for(int i=0;i<n;i++)
        if(!visited[i])
        return false;
        return true;
    }
}
