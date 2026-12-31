class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String,List<String>>adj = new HashMap<>();

        for(List<String> ticket : tickets){
            adj.putIfAbsent(ticket.get(0),new ArrayList<>());
        }

        tickets.sort((a,b)->a.get(1).compareTo(b.get(1)));
        for(List<String> ticket : tickets){
            adj.get(ticket.get(0)).add(ticket.get(1));
        }

        List<String> res = new ArrayList<>();
        res.add("JFK");
        if(dfs("JFK",res,adj,tickets.size()+1)){
            return res;
        }

        return new ArrayList<>();
    }

    public boolean dfs(String source, List<String> res, Map<String,List<String>>adj, int target){
        if(res.size()==target){
            return true;
        }
        if(!adj.containsKey(source)){
            return false;
        }
        List<String> tmp = new ArrayList<>(adj.get(source));
        for(int i=0;i<tmp.size();i++){
            String nextCity = tmp.get(i);
            adj.get(source).remove(i);
            res.add(nextCity);
            if(dfs(nextCity,res,adj,target))return true;
            res.remove(res.size()-1);
            adj.get(source).add(i,nextCity);
        }
        return false;
    }
}
