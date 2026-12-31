class Solution {
    public int[] findRedundantConnection(int[][] edges) {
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
