class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        backtracking(0,res,new ArrayList<>(),s);
        return res;
    }

    public void backtracking(int start, List<List<String>> res, List<String> partition, String s){
        if(start==s.length()){
            res.add(new ArrayList<>(partition));
        }
        else{
                for(int i = start;i<s.length();i++){
                if(!isPalindrome(s,start,i)){
                    continue;
                }
                partition.add(s.substring(start,i+1));
                backtracking(i+1,res,partition,s);
                partition.remove(partition.size()-1);
            }
        }
    }

    public boolean isPalindrome(String s, int left, int right){
        while(left<right){
            if(s.charAt(left++)!=s.charAt(right--))return false;
        }
        return true;
    }
}
