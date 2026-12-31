class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            graph.get(edges[i][0]).add(edges[i][1]);
            graph.get(edges[i][1]).add(edges[i][0]);
        }

        Set<Integer> visited = new HashSet<>();
     
        if(!dfs(0,-1,graph,visited)){
            return false;
        }
  
        return visited.size()==n;
    }

    public boolean dfs(int currNode, int parent, List<List<Integer>> graph,Set<Integer>visited){
        if(visited.contains(currNode)){
            return false;
        }
        visited.add(currNode);
        for(int neigh : graph.get(currNode)){
            if(neigh==parent){
                continue;
            }
            if(!dfs(neigh,currNode,graph,visited)){
                return false;
            }
        }
        return true;
    }
}
