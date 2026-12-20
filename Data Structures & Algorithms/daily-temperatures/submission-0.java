class Solution {
    class Pair{
        int val;
        int index;

        Pair(int val, int index) {
            this.val = val;
            this.index = index;
        }
    }
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Pair> stack = new Stack<>();
        int[] result = new int[temperatures.length];

        for(int i = temperatures.length - 1; i >= 0; i--) {
            int val = temperatures[i];

            while(!stack.empty() && stack.peek().val <= val) {
                stack.pop();
            }

            result[i] = stack.empty() ? 0 : stack.peek().index - i;
            
            stack.push(new Pair(val, i));
        }

        return result;
    }
}
