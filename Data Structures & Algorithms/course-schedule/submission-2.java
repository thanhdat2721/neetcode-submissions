class Solution {
    Map<Integer,List<Integer>>preMap = new HashMap<>();
    Set<Integer>visited = new HashSet<>();
    int[] indegree;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // for(int i = 0;i<numCourses;i++){
        //     preMap.put(i,new ArrayList<>());
        // }

        // for(int[] pre : prerequisites){
        //     preMap.get(pre[0]).add(pre[1]);
        // }

        // for(int c = 0;c<numCourses;c++){
        //     if(!dfs(c)){
        //         return false;
        //     }
        // }
        // return true;
        indegree = new int[numCourses];
        for(int[] pre : prerequisites){
            int course = pre[0];
            int prerequisite = pre[1];
            preMap.computeIfAbsent(course,c->new ArrayList<>()).add(prerequisite);
            indegree[prerequisite]++;
        }
        Queue<Integer>q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0)q.offer(i);
        }
        int processedCourses = 0;
        while(!q.isEmpty()){
            int course = q.poll();
            processedCourses++;
            if(preMap.containsKey(course)){
                for(int prereq : preMap.get(course)){
                    indegree[prereq]--;
                    if(indegree[prereq]==0){
                        q.offer(prereq);
                    }
                }
            }
        }
        return processedCourses == numCourses;

    }

    public boolean dfs(int crs){
        if(visited.contains(crs)){
            return false;
        }

        if(preMap.get(crs).isEmpty())return true;
        visited.add(crs);
        for(int pre : preMap.get(crs)){
            if(!dfs(pre))return false;
        }
        visited.remove(crs);
        preMap.put(crs,new ArrayList<>());
        return true;
    }
}
