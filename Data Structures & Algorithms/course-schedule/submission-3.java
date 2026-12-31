class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> graph = new HashMap<>();
        int[] indegree = new int[numCourses];
        for(int[] pre : prerequisites){ 
            graph.computeIfAbsent(pre[1],k->new ArrayList<>()).add(pre[0]);
            indegree[pre[0]]++;
        }
        Queue<Integer>q = new LinkedList<>();

        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        int finish=0;
        while(!q.isEmpty()){
            int currCourse = q.poll();
            finish++;
            if(graph.containsKey(currCourse)){
                for(int neigh : graph.get(currCourse)){
                    if(--indegree[neigh]==0)q.offer(neigh);
                }
            }
        }
        return finish == numCourses;
    }
}
