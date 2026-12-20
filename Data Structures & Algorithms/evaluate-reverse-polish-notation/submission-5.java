class Solution {
    boolean isOperator(String str) {
        String[] operators = new String[]{"+", "-", "*", "/"};
        
        for(String operator : operators) {
            if(operator.equals(str)) return true;
        }

        return false;
    }

    void add(Stack<Integer> stack) {
        int first = stack.peek();
        stack.pop();
        int second = stack.peek();
        stack.pop();

        stack.push(first + second);
    }

    void subtract(Stack<Integer> stack) {
        int first = stack.peek();
        stack.pop();
        int second = stack.peek();
        stack.pop();

        stack.push(second - first);
    }

    void multiply(Stack<Integer> stack) {
        int first = stack.peek();
        stack.pop();
        int second = stack.peek();
        stack.pop();

        stack.push(first * second);
    }

    void divide(Stack<Integer> stack) {
        int first = stack.peek();
        stack.pop();
        int second = stack.peek();
        stack.pop();

        stack.push(second / first);
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for(String str : tokens) {
            if(!isOperator(str)) {
                stack.push(Integer.valueOf(str));
                continue;
            }

            if(str.equals("+")) {
                add(stack);
            }

            if(str.equals("-")) {
                subtract(stack);
            }

            if(str.equals("*")) {
                multiply(stack);
            }

            if(str.equals("/")) {
                divide(stack);
            }
        }

        return stack.peek();
    }
}
