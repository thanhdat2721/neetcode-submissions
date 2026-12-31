class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 0;
        Set<Integer>s = new HashSet<>();
        for(int num:nums){
            s.add(num);
        }

        for(int num:nums){
            int length = 0, curr = num;
            while(s.contains(curr)){
                length++;
                curr++;
            }
            max = Math.max(max,length);
        }
        return max;
    }
}
