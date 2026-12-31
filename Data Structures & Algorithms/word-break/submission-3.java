class Solution {
    Map<Integer,Boolean> memo = new HashMap<>();
    public boolean wordBreak(String s, List<String> wordDict) {
        // memo.put(s.length(),true);
        // return dfs(s,wordDict,0);
        boolean[] dp = new boolean[s.length()+1];
        dp[s.length()]=true;
        for(int i=s.length()-1;i>=0;i--){
            for(String w : wordDict){
                 if(i+w.length()<=s.length() 
                 && s.substring(i,i+w.length()).equals(w)){
                    dp[i] = dp[i+w.length()];
                 }
                 if(dp[i]){
                    break;
                 }
            }
        }
        return dp[0];
    }

    public boolean dfs(String s, List<String> wordDict, int i){
        if(memo.containsKey(i)){
            return memo.get(i);
        }
        if(i==s.length()){
            return true;
        }

        for(String word:wordDict){
            if(i+word.length()<=s.length() && s.substring(i,i+word.length()).equals(word)){
                if(dfs(s,wordDict,i+word.length())){
                    memo.put(i,true);
                    return true;
                }
            }
        }
        memo.put(i,false);
        return false;
    }
}
