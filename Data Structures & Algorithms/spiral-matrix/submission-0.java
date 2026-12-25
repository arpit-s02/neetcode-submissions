class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int n = matrix.length;
        int m = matrix[0].length;
        int total = n * m;
        int top = 0;
        int right = m - 1;
        int bottom = n - 1;
        int left = 0;

        while(result.size() < total) {
            for(int i = left; i <= right && top <= bottom; i++) {
                result.add(matrix[top][i]);
            }

            top++;

            for(int i = top; i <= bottom && right >= left; i++) {
                result.add(matrix[i][right]);
            }

            right--;

            for(int i = right; i >= left && bottom >= top; i--) {
                result.add(matrix[bottom][i]);
            }

            bottom--;

            for(int i = bottom; i >= top && left <= right; i--) {
                result.add(matrix[i][left]);
            }

            left++;
        }

        return result;
    }
}
