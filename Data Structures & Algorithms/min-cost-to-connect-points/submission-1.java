class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Map<Integer,List<int[]>> adj = new HashMap<>();
        for(int i=0;i<n;i++){
            int x1 = points[i][0];
            int y1 = points[i][1];
            for(int j=i+1;j<n;j++){
                int x2 = points[j][0];
                int y2 = points[j][1];
                int dist = Math.abs(x1-x2) + Math.abs(y1-y2);
                adj.computeIfAbsent(i,k->new ArrayList<>()).add(new int[]{dist,j});
                adj.computeIfAbsent(j,k->new ArrayList<>()).add(new int[]{dist,i});
            }
        }

        int res = 0;
        Set<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        pq.offer(new int[]{0,0});
        while(visited.size()<n){
            int[] curr = pq.poll();
            int dist = curr[0];
            int i = curr[1];
            if(visited.contains(i))continue;
            visited.add(i);
            res+=dist;
            for(int[] nei : adj.getOrDefault(i,Collections.emptyList())){
                int neiDist = nei[0];
                int neiIndex = nei[1];
                if(!visited.contains(neiIndex)){
                        pq.offer(new int[]{neiDist,neiIndex});
                }
            }
        }
        return res;
    }
}
