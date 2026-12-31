class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        UnionFind uf = new UnionFind(n);
        List<int[]> edges = new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int dist = Math.abs(points[i][0]-points[j][0]) + Math.abs(points[i][1]-points[j][1]);
                edges.add(new int[]{dist,i,j});
            }
        }
        Collections.sort(edges,(a,b)->a[0]-b[0]);
        int res = 0;
        for(int[] edge :  edges){
            if(uf.union(edge[1],edge[2])){
                res+=edge[0];
            }
        }
        return res;
    }

    class UnionFind {
        int[] parents;
        int[] sizes;
        public UnionFind(int n){
            parents = new int[n+1];
            sizes = new int[n+1];
            for(int i=0;i<=n;i++){
                parents[i]=i;
                sizes[i]=1;
            }
        }

        public int find(int x){
            if(x!=parents[x]){
                parents[x] = find(parents[x]);
            }
            return parents[x];
        }

        public boolean union(int u, int v){
            int du = find(u);
            int dv = find(v);
            if(du==dv)return false;
            if(sizes[du]>sizes[dv]){
                parents[dv]=du;
                sizes[du]+=sizes[dv];
            }else if(sizes[du]<sizes[dv]){
                parents[du]=dv;
                sizes[dv]+=sizes[du];
            }else{
                parents[dv]=du;
                sizes[du]+=sizes[dv];
            }
            return true;
        }
    }
}
