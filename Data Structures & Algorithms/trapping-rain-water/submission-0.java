class Solution {
    public int trap(int[] height) {
        if(height==null || height.length==0)return 0;
        int res = 0;
        int n = height.length;
        for(int i=0;i<height.length;i++){
            int maxL = height[i];
            int maxR = height[i];
            for(int l = 0;l<i;l++){
                maxL = Math.max(height[l],maxL);
            }

            for(int r = i+1;r<n;r++){
                maxR = Math.max(height[r],maxR);
            }

            res+= Math.min(maxL,maxR)-height[i];
        }
        return res;
    }
}
