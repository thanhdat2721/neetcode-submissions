class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        if(src==dst){
            return -1;
        }
        Map<Integer,List<int[]>> adjs = new HashMap<>();
        int[][] dist = new int[n][k+2];
        for(int[] d : dist){
            Arrays.fill(d,Integer.MAX_VALUE);
        }
        dist[src][0]=0;
        for(int[] flight : flights){
            adjs.putIfAbsent(flight[0], new ArrayList<>());
            adjs.get(flight[0]).add(new int[]{flight[1],flight[2]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.offer(new int[]{src,0,0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int city = curr[0];
            int cost = curr[1];
            int stop = curr[2];
            if(city==dst)return cost;
            if(stop>k){
                continue;
            }
            if (!adjs.containsKey(city)) continue;

            for(int[] neigh : adjs.get(city)){
                int nextAir = neigh[0];
                int newCost = neigh[1]+cost;
                if(newCost < dist[nextAir][stop+1]){
                    dist[nextAir][stop+1]=newCost;
                    pq.offer(new int[]{nextAir,newCost,stop+1});
                }
            }
        }
        return -1;
    }
}
