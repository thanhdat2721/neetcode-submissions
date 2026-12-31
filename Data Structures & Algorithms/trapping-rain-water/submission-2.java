class Solution {
    public int trap(int[] height) {
        if(height==null || height.length==0)return 0;
        int res = 0;
        int n = height.length;
        // for(int i=0;i<height.length;i++){
        //     int maxL = height[i];
        //     int maxR = height[i];
        //     for(int l = 0;l<i;l++){
        //         maxL = Math.max(height[l],maxL);
        //     }

        //     for(int r = i+1;r<n;r++){
        //         maxR = Math.max(height[r],maxR);
        //     }

        //     res+= Math.min(maxL,maxR)-height[i];
        // }

        // int[] preMax = new int[n];
        // int[] suffMax = new int[n];
        // preMax[0] = height[0];
        // for(int i=1;i<n;i++){
        //     preMax[i] = Math.max(preMax[i-1],height[i]);
        // }

        // suffMax[n-1] = height[n-1];
        // for(int i=n-2;i>=0;i--){
        //     suffMax[i] = Math.max(suffMax[i+1],height[i]);
        // }

        // for(int i=0;i<n;i++){
        //     res+= Math.min(preMax[i],suffMax[i])-height[i];
        // }

        int l = 0, r = height.length-1;
        int maxL = height[l], maxR = height[r];
        while(l<r){
            if(height[l]<height[r]){
                l++;
                maxL = Math.max(maxL,height[l]);
                res+= maxL - height[l];
            }else{
                r--;
                maxR = Math.max(maxR,height[r]);
                res+= maxR - height[r];
            }
        }
        return res;
    }
}
