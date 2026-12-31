class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder stack = new StringBuilder();
        //dfs("",n,res);
        backtracking(0,0,n,res,stack);
        return res;                                                                        
    }

    void backtracking(int openN, int closeN, int n, List<String> res, StringBuilder stack){
        if(openN == closeN && openN == n){
            res.add(stack.toString());
            return;
        }
        if(openN<n){
            stack.append('(');
            backtracking(openN+1,closeN,n,res,stack);
            stack.deleteCharAt(stack.length()-1);
        }

        if(closeN < openN){
            stack.append(')');
            backtracking(openN,closeN+1,n,res,stack);
            stack.deleteCharAt(stack.length()-1);
        }
    }

    void dfs(String s, int n, List<String>res){
        if(n*2==s.length()){
            if(isValid(s))res.add(s);
            return;
        }

        dfs(s+"(",n,res);
        dfs(s+")",n,res);
    }

    public boolean isValid(String s){
        int open =0;
        for(char c:s.toCharArray()){
            open+= c=='('?1:-1;
            if(open<0)return false;
        }
        return open == 0;
    }
}
