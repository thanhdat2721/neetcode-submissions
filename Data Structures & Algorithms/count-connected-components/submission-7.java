class Solution {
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

        public int find(int x){
            int curr = x;
            while(curr != parents[curr]){
                parents[curr] = parents[parents[curr]];
                curr = parents[curr];
            }
            return curr;
        }

        public boolean union(int x, int y){
            int px = find(x);
            int py = find(y);
            if(px==py){
                return false;
            }
            if(rank[py]>rank[px]){
                parents[px]=py;
            }else if(rank[py]<rank[px]){
                parents[py]=px;
            }else {
                parents[py]=px;
                rank[px]+=rank[py];
            }
            // if(rank[py]>rank[px]){
            //     int temp =px;
            //     px = py;
            //     py=temp;
            // }
            // parents[py]=px;
            // rank[px]+=rank[py];
            return true;
        }
    }
    public int countComponents(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);

        int res = n;
        for(int[] edge : edges){
            if(uf.union(edge[0],edge[1])){
                res--;
            }
        }
        return res;
    }
    public int countComponents1(int n, int[][] edges) {
        List<List<Integer>> adjs = new ArrayList<>();
        boolean[] visited = new boolean[n];

        for(int i=0;i<n;i++){
            adjs.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            adjs.get(edges[i][0]).add(edges[i][1]);
            adjs.get(edges[i][1]).add(edges[i][0]);
        }
        int res = 0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i,adjs,visited);
                res++;
            }
        }
        return res;
    }

    public void dfs(int node,  List<List<Integer>> adjs, boolean[] visited){
        visited[node]=true;
        for(int neigh : adjs.get(node)){
            if(!visited[neigh]){
                dfs(neigh,adjs,visited);
            }
        }
    }
}
