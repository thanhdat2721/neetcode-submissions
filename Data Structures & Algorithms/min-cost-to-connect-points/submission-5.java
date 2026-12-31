class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Map<Integer,List<int[]>> adjs = new HashMap<>();
        for(int i=0;i<n;i++){
            int x1 = points[i][0];
            int y1 = points[i][1];
            for(int j=i+1;j<n;j++){
                int x2 = points[j][0];
                int y2 = points[j][1];

                int dist = Math.abs(x1-x2)+Math.abs(y1-y2);
                adjs.computeIfAbsent(i,k->new ArrayList<>()).add(new int[]{dist,j});
                adjs.computeIfAbsent(j,k->new ArrayList<>()).add(new int[]{dist,i});
            }
        }
        Set<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        pq.offer(new int[]{0,0});
        int res = 0;

        while(visited.size()<n){
            int[] curr = pq.poll();
            int node = curr[1];
            int weight = curr[0];
            if(visited.contains(node)){
                continue;
            }
            res+=weight;
            visited.add(node);

            for(int[] neigh : adjs.getOrDefault(node,Collections.emptyList())){
                if(!visited.contains(neigh[1])){
                    pq.offer(neigh);
                }
            }
        }
        return res;
    }
    public int minCostConnectPoints1(int[][] points) {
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
