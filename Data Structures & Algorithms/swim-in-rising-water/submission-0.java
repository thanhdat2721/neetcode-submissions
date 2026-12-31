class Solution {
    public int swimInWater(int[][] grid) {
        int[][] dirs = {
            {0, 1}, {0, -1}, {1, 0}, {-1, 0}
        };
        int N = grid.length;
        boolean[][] visited = new boolean[N][N];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b)->a[0]-b[0]);
        minHeap.offer(new int[]{grid[0][0],0,0});
        visited[0][0]=true;
        while(!minHeap.isEmpty()){
            int[] curr = minHeap.poll();
            int t = curr[0], r = curr[1], c = curr[2];
            if(r==N-1 && c==N-1){
                return t;
            }
            for(int[] dir : dirs){
                int neiR = r + dir[0];
                int neiC = c + dir[1];
                if(neiR>=0 && neiC>=0 && neiR<N && neiC<N && !visited[neiR][neiC]){
                    visited[neiR][neiC] = true;
                    int maxTime = Math.max(t,grid[neiR][neiC]);
                    minHeap.offer(new int[]{maxTime,neiR,neiC});
                }
            }
        }
        return N * N;
    }
}
