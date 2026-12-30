class MinStack {
    Deque<Integer> stack;
    Deque<Integer> mins;

    public MinStack() {
        stack = new ArrayDeque<>();
        mins = new ArrayDeque<>();  
    }
    
    public void push(int val) {
        stack.push(val);
        if (mins.size() != 0) {
        int min = mins.peek();
        if (min >= val) {
            mins.push(val);
        }
        else if (min < val) {
            mins.push(min);
        }
        }
        else {
            mins.push(val);
        }
    }
    
    public void pop() {
        stack.pop();
        mins.pop();
    }
    
    public int top() {
        int result = stack.peek();
        return result;
    }
    
    public int getMin() {
        int result = mins.peek();  
        return result;
    }
}
