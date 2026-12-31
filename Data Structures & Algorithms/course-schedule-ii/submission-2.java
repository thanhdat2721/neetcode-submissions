class Solution {

    public int[] findOrder(int numCourses, int[][] prerequisites){
        Map<Integer,List<Integer>> graph = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        Set<Integer> cycle = new HashSet<>();
        List<Integer> output = new ArrayList<>();
        int[] res = new int[numCourses];
        for(int[] preq : prerequisites){
            graph.computeIfAbsent(preq[0],k->new ArrayList<>()).add(preq[1]);
        }

        for(int course = 0;course<numCourses;course++){
            if(!dfs(course, graph, visited, cycle, output))return new int[0];
        }

        for(int i=0;i<numCourses;i++){
            res[i] = output.get(i);
        }
        return res;
    }

    public boolean dfs(int course, Map<Integer,List<Integer>> graph,
     Set<Integer> visited, Set<Integer>cycle, List<Integer>output){
        if(cycle.contains(course)){
            return false;
        }
        if(visited.contains(course))return true;
        cycle.add(course);
        for(int neigh : graph.getOrDefault(course,Collections.emptyList())){
            if(!dfs(neigh,graph,visited,cycle,output)){
                return false;
            }
        }
        visited.add(course);
        cycle.remove(course);
        output.add(course);
        return true;
    }
    public int[] findOrder1(int numCourses, int[][] prerequisites) {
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

