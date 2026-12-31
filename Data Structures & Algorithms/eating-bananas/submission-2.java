class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // int speed = 1;

        // while(true){
        //     long total = 0;
        //     for(int pile : piles){
        //         total+=(int)Math.ceil((double)pile/speed);
        //     }

        //     if(total<=h){
        //         return speed;
        //     }
        //     speed++;
        // }

        int l=1;
        int r = Arrays.stream(piles).max().getAsInt();
        int res = r;

        while(l<=r){
            int k = l + (r-l)/2;
            long total = 0;
            for(int pile : piles){
                total+=(int)Math.ceil((double)pile/k);
            }

            if(total <= h){
                res=k;
                r = k-1;
            }else l = k+1;
        }
        return res;
    }
}
