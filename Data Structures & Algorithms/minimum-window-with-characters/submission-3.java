class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty())return "";

        Map<Character, Integer> countT = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for(char c : t.toCharArray()){
            countT.put(c,countT.getOrDefault(c,0)+1);
        }

        int maxLength = Integer.MAX_VALUE;
        int[] res = new int[]{-1,-1};
        int l = 0, have=0,need = countT.size() ;
        for(int r = 0;r<s.length();r++){
            char c = s.charAt(r);
            window.put(c,window.getOrDefault(c,0)+1);
            if(countT.containsKey(c) && countT.get(c).equals(window.get(c))){
                have++;
            }

            while(have==need){
                if(r-l+1<maxLength){
                    maxLength = r-l+1;
                    res[0]=l;
                    res[1]=r;
                }

                char left = s.charAt(l);
                window.put(left,window.get(left)-1);
                if(countT.containsKey(left) && window.get(left)<countT.get(left)){
                    have--;
                }
                l++;
            }
        }

        // for(int i=0;i<s.length();i++){
        //     Map<Character,Integer> countS = new HashMap<>();
        //     for(int j=i;j<s.length();j++){
        //          countS.put(s.charAt(j),countS.getOrDefault(s.charAt(j),0)+1);

        //          boolean flag = true;

        //          for(char c : countT.keySet()){
        //             if(countS.getOrDefault(c,0)<countT.get(c)){
        //                 flag = false;
        //                 break;
        //             }
        //          }

        //          if(flag && (j-i+1)<maxLength){
        //             maxLength = j-i+1;
        //             res[0] = i;
        //             res[1] = j;
        //          }
        //     }
        // }
        return maxLength == Integer.MAX_VALUE ? "" : s.substring(res[0],res[1]+1);
    }
}
