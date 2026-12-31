class Solution {
    List<List<Integer>> graph = new ArrayList<>();
    Set<Integer> cycle = new HashSet<>();
    boolean[] visited;
    int cycleStart=-1;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        visited = new boolean[n+1];
        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        dfs(1,-1);
        for(int i=edges.length-1;i>=0;i--){
            int u = edges[i][0];
            int v = edges[i][1];
            if(cycle.contains(u) && cycle.contains(v)){
                return edges[i];
            }
        }
        return new int[0];
    }

    public boolean dfs(int node, int parent){
        if(visited[node]){
            cycleStart=node;
            return true;
        }
        visited[node]=true;
        for(int neigh : graph.get(node)){
            if(neigh==parent)continue;
            if(dfs(neigh,node)){
                if(cycleStart!=-1){
                    cycle.add(node);
                }
                if(node==cycleStart){
                    cycleStart=-1;
                }
                return true;
            }
        }
        return false;
    }
    public int[] findRedundantConnection1(int[][] edges) {
        int n = edges.length;
        // Map<Integer,List<Integer>> graph = new HashMap<>();
        // for(int i=1;i<=n;i++){
        //     graph.put(i,new ArrayList<>());
        // }

        // for(int[] edge : edges){
        //     graph.get(edge[0]).add(edge[1]);
        //     graph.get(edge[1]).add(edge[0]);
        // }

        UnionFind uf = new UnionFind(n);
        int[] res = null;
        for(int[] edge : edges){
            if(!uf.union(edge[0],edge[1])){
               res=edge;
            }
        }
        return res;
    }

    class UnionFind{
        int[] parents;
        int[] ranks;

        public UnionFind(int n){
            parents = new int[n+1];
            ranks = new int[n+1];
            for(int i=0;i<n;i++){
                parents[i] = i;
                ranks[i] = 1;
            }
        }

        public int find(int x){
            if(x==parents[x]){
                return x;
            }
            return parents[x] = find(parents[x]);
        }

        public boolean union(int u, int v){
            int rootU = find(u);
            int rootV = find(v);
            if(rootU==rootV){
                return false;
            }
            if(ranks[rootU]>ranks[rootV]){
                parents[rootV] = rootU;
                ranks[rootU]+=ranks[rootV];
            }else if(ranks[rootU]<ranks[rootV]){
                parents[rootU] = rootV;
                ranks[rootV]+=ranks[rootU];
            }else{
                parents[rootU] = rootV;
                ranks[rootV]+=ranks[rootU];
            }
            return true;
        }
    }
}
