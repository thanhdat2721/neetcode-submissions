class MinStack {
    Stack<Long> stack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();
    long min;
    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }
    
    public void push(int val) {
        // stack.push(val);
        // if(minStack.isEmpty() || val <= minStack.peek()){
        //     minStack.push(val);
        // }
        if(stack.isEmpty()){
            stack.push(0L);
            min = val;
        }else{
            stack.push(val-min);
            if(val<min)min=val;
        }
    }
    
    public void pop() {
        // if(stack.isEmpty())return;
        // int tmp = stack.pop();
        // if(tmp == minStack.peek()){
        //     minStack.pop();
        // }
        if(stack.isEmpty())return;
        long top = stack.pop();
        if(top<0)min = min-top;
    }
    
    public int top() {
        // return stack.peek();
        long top = stack.peek();
        if(top>0){
            return (int)(top+min);
        }
        return (int)min;
    }
    
    public int getMin() {
        // return minStack.peek();
        return (int)min;
    }
}
