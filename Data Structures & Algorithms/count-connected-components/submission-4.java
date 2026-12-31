class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adjs = new ArrayList<>();
        boolean[] visited = new boolean[n];

        for(int i=0;i<n;i++){
            adjs.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            adjs.get(edges[i][0]).add(edges[i][1]);
            adjs.get(edges[i][1]).add(edges[i][0]);
        }
        int res = 0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i,adjs,visited);
                res++;
            }
        }
        return res;
    }

    public void dfs(int node,  List<List<Integer>> adjs, boolean[] visited){
        visited[node]=true;
        for(int neigh : adjs.get(node)){
            if(!visited[neigh]){
                dfs(neigh,adjs,visited);
            }
        }
    }
}
