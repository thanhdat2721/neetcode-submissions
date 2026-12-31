class Solution {
    /* idea using using bucket sort create a buckket arr then count the frequency*/
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> m = new HashMap<>();
        int[] res = new int[k];
        for(int i : nums){
            m.put(i, m.getOrDefault(i, 0) + 1);
        }
        PriorityQueue<Pair<Integer,Integer>> pq = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        for(int key : m.keySet() ){
            Pair p = new Pair<>(key,m.get(key));
            pq.offer(p);
        }
        int i=0;
        while(i<k){
            res[i]=pq.poll().getKey();
            i++;
        }
        return res;
    }
}
