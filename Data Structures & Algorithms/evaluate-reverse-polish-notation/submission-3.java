class Solution {
    public int evalRPN(String[] tokens) {
        // List<String> tokenList = new ArrayList<>(Arrays.asList(tokens));
        // while(tokenList.size()>1){
        //     for(int i=0;i<tokenList.size();i++){
        //         String token = tokenList.get(i);
        //         int result = 0;
        //         if("+-*/".contains(token)){
        //             int firstNumber = Integer.parseInt(tokenList.get(i-2));
        //             int secondNumber = Integer.parseInt(tokenList.get(i-1));
        //             if(token.equals("+")){
        //                 result = firstNumber + secondNumber;
        //             }else if(token.equals("-")){
        //                 result = firstNumber - secondNumber;
        //             }else if(token.equals("*")){
        //                 result = secondNumber * firstNumber;
        //             }else{
        //                 result = firstNumber / secondNumber;
        //             }

        //             tokenList.set(i-2,String.valueOf(result));
        //             tokenList.remove(i);
        //             tokenList.remove(i-1);
        //             break;
        //         }
        //     }
        // }
        // return Integer.parseInt(tokenList.get(0));

        Stack<Integer> stack = new Stack<>();

        for(String token : tokens){
            if(token.equals("+")){
                stack.push(stack.pop()+stack.pop());
            }else if(token.equals("-")){
                int first = stack.pop();
                int second = stack.pop();
                stack.push(second-first);
            }else if(token.equals("*")){
                stack.push(stack.pop()*stack.pop());
            }else if(token.equals("/")){
                int first = stack.pop();
                int second = stack.pop();
                stack.push(second/first);
            }
            else stack.push(Integer.parseInt(token));
        }
        return stack.peek();
    }
}
