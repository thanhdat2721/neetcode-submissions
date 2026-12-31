class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer,List<int[]>> edges = new HashMap<>();
        for(int[] time : times){
            edges.computeIfAbsent(time[0],t->new ArrayList<>()).add(new int[]{time[1],time[2]});
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a->a[1]));
        pq.offer(new int[]{k,0});
        int res = 0;
        Set<Integer> visited = new HashSet<>();
        while(!pq.isEmpty()){
            int[] curr= pq.poll();
            int n1 = curr[0], w1 = curr[1];
            if(visited.contains(n1))continue;
            visited.add(n1);
            res=w1;
            if(edges.containsKey(n1)){
                for(int[] nei : edges.get(n1)){
                    int n2 = nei[0];
                    int w2 = nei[1];
                    if(!visited.contains(n2)){
                        pq.offer(new int[]{n2,w2+w1});
                    }
                }
            }
        }
        return visited.size()==n ? res : -1;
    }
}
