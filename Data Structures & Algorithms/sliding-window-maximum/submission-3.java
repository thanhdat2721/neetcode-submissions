class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n-k+1];

        // PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->b[0]-a[0]);
        // int idx = 0;
        // for(int i=0;i<nums.length;i++){
        //     pq.offer(new int[]{nums[i],i});
        //     if(i>=k-1){
        //         while(pq.peek()[1]<=i-k){
        //             pq.poll();
        //         }
        //         res[idx++] = pq.peek()[0];
        //     }
            
        // }

        Deque<Integer> dq = new LinkedList<>();
        int l=0,r=0;
        while(r<n){
            while(!dq.isEmpty() && nums[dq.getLast()]<nums[r]){
                dq.removeLast();
            }
            dq.addLast(r);
            if(l>dq.getFirst()){
                dq.removeFirst();
            }

            if(r+1>=k){
                res[l] = nums[dq.getFirst()];
                l++;
            }
            r++;
        }
        return res;
        // for(int i=0;i<n-k+1;i++){
        //     int max = nums[i];
        //     for(int j=i;j<i+k;j++){
        //         max = Math.max(max,nums[j]);
        //     }
        //     res[i]=max;
        // }

        // return res;
    }
}
