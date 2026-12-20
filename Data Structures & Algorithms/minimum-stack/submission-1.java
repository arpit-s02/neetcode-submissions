class MinStack {
    Stack<Integer> stack;
    Stack<Integer> minimum;

    public MinStack() {
        stack = new Stack<>();
        minimum = new Stack<>();
    }
    
    public void push(int val) {
        stack.push(val);

        if(minimum.empty() || val <= minimum.peek()) {
            minimum.push(val);
        }
    }
    
    public void pop() {
        if(minimum.peek().intValue() == stack.peek().intValue()) {
            minimum.pop();
        }

        stack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minimum.peek();
    }
}
