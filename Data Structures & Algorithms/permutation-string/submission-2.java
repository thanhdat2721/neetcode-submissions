class Solution {
    public boolean checkInclusion(String s1, String s2) {
        // char[] s1Arr = s1.toCharArray();
        // Arrays.sort(s1Arr);

        // String sortedS1 = new String(s1Arr);
        // for(int i=0;i<s2.length();i++){
        //     for(int j=i;j<s2.length();j++){
        //         char[] subS2Arr = s2.substring(i,j+1).toCharArray();
        //         Arrays.sort(subS2Arr);

        //         String sortedS2 = new String(subS2Arr);
        //         if(sortedS1.equals(sortedS2)){
        //             return true;
        //         }
        //     }
        // }

        if(s1.length()>s2.length()){
            return false;
        }

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        for(int i=0;i<s1.length();i++){
            count1[s1.charAt(i)-'a']++;
            count2[s2.charAt(i)-'a']++;
        }

        int matches = 0;
        for(int i=0;i<26;i++){
            if(count1[i]==count2[i])matches++;
        }

        int l = 0;
        for(int r=s1.length();r<s2.length();r++){
            if(matches == 26)return true;

            int index = s2.charAt(r)-'a';
            count2[index]++;
            if(count1[index] == count2[index]){
                matches++;
            }else if(count1[index]+1 == count2[index]){
                matches--;
            }

            index = s2.charAt(l)-'a';
            count2[index]--;
            if(count1[index] == count2[index]){
                matches++;
            }else if(count1[index]-1 == count2[index]){
                matches--;
            }
            l++;
        }
        return matches==26;
    }
}
