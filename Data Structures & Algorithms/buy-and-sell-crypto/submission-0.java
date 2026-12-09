class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int right = 1;
        int ans = 0;

        if (prices.length < 2) return 0;

        while(left < prices.length && right < prices.length) {
            if (prices[right] > prices[left]) {
                ans = Math.max(ans, prices[right] - prices[left]);
                right++;
            }
            else {
                left = right;
                right++;
            }
        }

        return ans;
    }
}
