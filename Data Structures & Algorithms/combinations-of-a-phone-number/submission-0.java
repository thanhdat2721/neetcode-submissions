class Solution {
    private List<String> res = new ArrayList<>();
    private String[] digitToChar = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "qprs", "tuv", "wxyz"
    };
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty())return res;
        backtracking(0,digits,"");
        return res;
    }

    public void backtracking(int start, String digits, String combination){
        if(combination.length()==digits.length()){
            res.add(combination);
            return;
        }
        String charDigit = digitToChar[digits.charAt(start)-'0'];
        for(char c : charDigit.toCharArray()){
            backtracking(start+1,digits,combination+c);
        }
    }
}
