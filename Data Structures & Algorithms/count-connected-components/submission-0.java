class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge :edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        int res = 0;
        for(int node = 0;node<n;node++){
            if(!visited[node]){
                bfs(node,visited,adj);
                res++;
            }
        }
        return res;
    }

    public void bfs(int node, boolean[] visited,List<List<Integer>> adj){
        Queue<Integer>q = new LinkedList<>();
        q.offer(node);
        visited[node] = true;
        while(!q.isEmpty()){
            int currNode = q.poll();
            for(int nei : adj.get(currNode)){
                if(!visited[nei]){
                    q.offer(nei);
                    visited[nei] = true;
                }
            }
        }
        
    }
}
