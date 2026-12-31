class Solution {
    Map<String,Boolean> memo = new HashMap<>();
    public boolean isInterleave(String s1, String s2, String s3) {
        return dfs(s1,s2,s3,0,0,0);
    }

    public boolean dfs(String s1, String s2, String s3, int i, int j, int k){
        if(k==s3.length()){
            return s1.length()==i && s2.length()==j;
        }
        String key = i + "_" + j + "_" + k;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        // if((s1.length()<=i || s2.length()<=j) && k<s3.length()){
        //     return false;
        // }
        boolean res = false;
        if(i<s1.length() && s1.charAt(i)==s3.charAt(k)){
            res = dfs(s1,s2,s3,i+1,j,k+1);
        } 
        if(j<s2.length() && s2.charAt(j)==s3.charAt(k)){
            res = dfs(s1,s2,s3,i,j+1,k+1);
        // }else if(s1.charAt(i)==s2.charAt(j) && s1.charAt(i)==s3.charAt(k)){
        //     res = dfs(s1,s2,s3,i+1,j+1,k+1);
        }
        memo.put(key,res);
        return res;
    }
}
