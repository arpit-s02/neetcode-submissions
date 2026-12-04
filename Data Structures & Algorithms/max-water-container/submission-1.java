class Solution {
    public int maxArea(int[] heights) {
        int start = 0;
        int end = heights.length - 1;
        int maxCapacity = 0;

        while(start < end) {
            int height = Math.min(heights[start], heights[end]);
            int width = end - start;
            int capacity = height * width;

            maxCapacity = Math.max(capacity, maxCapacity);

            if(heights[start] < heights[end]) {
                start++;
            }
            else {
                end--;
            }
        }

        return maxCapacity;
    }
}
