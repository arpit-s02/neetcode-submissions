class Solution {
    public int largestRectangleArea(int[] heights) {
        int ans = 0;
        Stack<int[]> stack = new Stack<>();

        for(int i = 0; i < heights.length; i++) {
            int lastIndex = i;

            while(!stack.empty() && heights[i] < stack.peek()[0]) {
                ans = Math.max(ans, stack.peek()[0] * (i - stack.peek()[1]));
                lastIndex = stack.peek()[1];
                stack.pop();
            }

            stack.add(new int[]{heights[i], lastIndex});
        }

        while(!stack.empty()) {
            ans = Math.max(ans, stack.peek()[0] * (heights.length - stack.peek()[1]));
            stack.pop();
        }

        return ans;
    }
}
