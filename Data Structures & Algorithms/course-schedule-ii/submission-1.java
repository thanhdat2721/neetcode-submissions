class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> graph = new HashMap<>();
        int[] res = new int[numCourses];
        int[] indegree = new int[numCourses];
        Queue<Integer>q = new LinkedList<>();
        int t=0;
        for(int[] preq : prerequisites){
            graph.computeIfAbsent(preq[1],k->new ArrayList<>()).add(preq[0]);
            indegree[preq[0]]++;
        }

        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.offer(i);
                res[t++]=i;
            }
        }
        int finish = 0;
        while(!q.isEmpty()){
            int currCourse = q.poll();
            finish++;
            if(graph.containsKey(currCourse)){
                for(int neigh : graph.get(currCourse)){
                    if(--indegree[neigh]==0){
                        q.offer(neigh);
                        res[t++]=neigh;
                    }
                }
            }
        }
        return finish==numCourses ? res :new int[0];
    }
}

