class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxRectangle = 0;
        Stack<int[]> stack = new Stack();

        for(int i=0;i<heights.length;i++){
            int start = i;
            while(!stack.isEmpty() && stack.peek()[0]>heights[i]){
                int[] top = stack.pop();
                int height = top[0];
                int index = top[1];
                maxRectangle = Math.max(maxRectangle,height * (i-index));
                start = index;
            }
            stack.push(new int[]{heights[i],start});
        }

        while(!stack.isEmpty()){
            int[] top = stack.pop();
            int height = top[0];
            int index = top[1];
            maxRectangle = Math.max(maxRectangle,height * (heights.length-index));
        }

        // for(int i=0;i<n;i++){
        //     int height = heights[i];

        //     int right = i+1;
        //     while(right<n && heights[right]>=height){
        //         right++;
        //     }

        //     int left = i;
        //     while(left>=0 && heights[left]>=height){
        //         left--;
        //     }

        //     right--;
        //     left++;
        //     maxRectangle = Math.max(maxRectangle,height * (right-left+1));

        // }
        return maxRectangle;
    }
}
