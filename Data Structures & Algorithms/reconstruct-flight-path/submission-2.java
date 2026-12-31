class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adjs = new HashMap<>();

        for(List<String> ticket : tickets){
            adjs.putIfAbsent(ticket.get(0), new PriorityQueue<>());
            adjs.get(ticket.get(0)).add(ticket.get(1));
        }
        LinkedList<String> res = new LinkedList<>();
        dfs("JFK",adjs,res);
        return res;
    }

    public void dfs(String start, Map<String, PriorityQueue<String>> adjs,LinkedList<String> res){
        PriorityQueue<String> dest = adjs.get(start);
        while(dest!=null && !dest.isEmpty()){
             String next = dest.poll();
             dfs(next,adjs,res);
        }
        res.addFirst(start);
    }
}
