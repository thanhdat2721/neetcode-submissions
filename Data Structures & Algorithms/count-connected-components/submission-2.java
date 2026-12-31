class Solution {
    public int countComponents(int n, int[][] edges) {
        // List<List<Integer>> adj = new ArrayList<>();
        // boolean[] visited = new boolean[n];
        // for(int i=0;i<n;i++){
        //     adj.add(new ArrayList<>());
        // }
        // for(int[] edge :edges){
        //     adj.get(edge[0]).add(edge[1]);
        //     adj.get(edge[1]).add(edge[0]);
        // }
        // int res = 0;
        // for(int node = 0;node<n;node++){
        //     if(!visited[node]){
        //         bfs(node,visited,adj);
        //         res++;
        //     }
        // }
        UnionFind uf = new UnionFind(n);
        int res = n;
        for(int[] edge : edges){
            if(uf.union(edge[0],edge[1]))res--;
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

    class UnionFind{
        int[] parents;
        int[] rank;
        public UnionFind(int n){
            parents = new int[n];
            rank = new int[n];
            for(int i=0;i<n;i++){
                parents[i]=i;
                rank[i]=1;
            }
        }

        public int find(int node){
            int curr = node;
            while(curr!= parents[curr]){
                parents[curr] = parents[parents[curr]];
                curr = parents[curr];
            }
            return curr;
        }

        public boolean union(int u, int v){
            int pu = find(u);
            int pv = find(v);
            if(pu==pv)return false;
            if(rank[pv]>rank[pu]){
                parents[pu]=pv;
                rank[pv]+=rank[pu];
            }else if(rank[pu]>rank[pv]){
                parents[pv]=pu;
                rank[pu]+=rank[pv];
            }else{
                parents[pv]=pu;
                rank[pu]++;
            }
            return true;
        }
    }
}
