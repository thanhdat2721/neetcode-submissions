class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dist = new int[n+1];
        Map<Integer,List<int[]>> graph = new HashMap<>();
        Arrays.fill(dist,Integer.MAX_VALUE);

        for(int i=0;i<times.length;i++){
            graph.putIfAbsent(times[i][0], new ArrayList<>());
            graph.get(times[i][0]).add(new int[]{times[i][1],times[i][2]});
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.offer(new int[]{k,0});
        Set<Integer> visited = new HashSet<>();
        int res = 0;
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int currNode = curr[0];
            int weight = curr[1];
            if(visited.contains(currNode)){
                continue;
            }
            if(weight>dist[currNode]){
                continue;
            }
            visited.add(currNode);
            res=weight;
            for(int[] neigh : graph.getOrDefault(currNode,Collections.emptyList())){
                int neighNode = neigh[0];
                if(visited.contains(neighNode)){
                    continue;
                }
                int newWeight = weight + neigh[1];
                if(newWeight<dist[neighNode]){
                    dist[neighNode]=newWeight;
                    pq.offer(new int[]{neighNode,newWeight});
                }
            }
        }
        //System.out.println(Arrays.toString(dist));
        return visited.size()==n ? res :-1;
    }
}
