class Solution {
    public int trap(int[] height) {
        int[] leftMax = new int[height.length];
        int[] rightMax = new int[height.length];
        int max = 0;
        int ans = 0;

        for(int i = 0; i < height.length; i++) {
            leftMax[i] = max;
            max = Math.max(height[i], max);
        }

        max = 0;
        
        for(int i = height.length - 1; i >= 0; i--) {
            rightMax[i] = max;
            max = Math.max(height[i], max);
        }

        for(int i = 0; i < height.length; i++) {
            int leftMaxHeight = leftMax[i];
            int rightMaxHeight = rightMax[i];

            int minHeight = Math.min(leftMaxHeight, rightMaxHeight);
            ans += Math.max(minHeight - height[i], 0);
        }

        return ans;
    }
}
