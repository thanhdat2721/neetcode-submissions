class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxRectangle = 0;


        for(int i=0;i<n;i++){
            int height = heights[i];

            int right = i+1;
            while(right<n && heights[right]>=height){
                right++;
            }

            int left = i;
            while(left>=0 && heights[left]>=height){
                left--;
            }

            right--;
            left++;
            maxRectangle = Math.max(maxRectangle,height * (right-left+1));

        }
        return maxRectangle;
    }
}
