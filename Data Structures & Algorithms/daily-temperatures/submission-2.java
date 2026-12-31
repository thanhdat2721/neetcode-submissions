class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];

        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(temperatures[j]<=temperatures[i]){
        //             continue;
        //         }else{
        //             res[i] = j-i;
        //             break;
        //         }
        //     }
        // }

        Stack<int[]> stack = new Stack<>();
        for(int i=0;i<n;i++){
            int temp = temperatures[i];
            while(!stack.isEmpty() && stack.peek()[0]< temp){
                int[] pair = stack.pop();
                res[pair[1]] = i - pair[1];
            }
            stack.push(new int[]{temp,i});
        }
        return res;
    }
}
