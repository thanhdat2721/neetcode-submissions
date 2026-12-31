class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer>[] freq = new List[nums.length+1];

        for(int i=0;i<freq.length;i++){
            freq[i] = new ArrayList<>();
        }

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int index = 0;

        for(int i = freq.length-1;i>0 && index<k;i--){
            for(int num:freq[i]){
                res[index++] = num;
                if(index==k)return res;
            }
        }
        return res;

        // PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->a[0]-b[0]);
        // for(Map.Entry<Integer,Integer>entry:map.entrySet()){
        //     q.offer(new int[]{entry.getValue(),entry.getKey()});
        //     if(q.size()>k){
        //         q.poll();
        //     }
        // }

        // int[] res = new int[k];

        // for(int i=0;i<k;i++){
        //     res[i]=q.poll()[1];
        // }
        // return res;
    }
}
