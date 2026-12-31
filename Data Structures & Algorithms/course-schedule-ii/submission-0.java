class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> preMap = new HashMap<>();
        int[] indegree = new int[numCourses];

        for(int[] pre : prerequisites){
            preMap.computeIfAbsent(pre[0],k->new ArrayList<>()).add(pre[1]);
            indegree[pre[1]]++;
        }

        int total = 0;
        Queue<Integer>q = new LinkedList<>();
        int[] res = new int[numCourses];
        for(int course = 0;course<numCourses;course++){
            if(indegree[course]==0)q.offer(course);
        }

        while(!q.isEmpty()){
            int course = q.poll();
            res[numCourses-total-1]=course;
            total++;
            if(preMap.containsKey(course)){
                for(int prereq : preMap.get(course)){
                    indegree[prereq]--;
                    if(indegree[prereq]==0)q.offer(prereq);
                }
            }  
        }
        if(total!=numCourses)return new int[0];
        return res;
    }
}
