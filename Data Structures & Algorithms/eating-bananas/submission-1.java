class Solution {
    boolean canFinish(int[] piles, int k, int h) {
        int time = 0;

        for(int val : piles) {
            time += Math.ceil((double) val / k);
        }

        return time <= h ? true : false;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;

        for(int val : piles) {
            max = Math.max(max, val);
        }

        int start = 1;
        int end = max;
        int ans = Integer.MAX_VALUE;

        while(start <= end) {
            int mid = (start + end) / 2;

            if(canFinish(piles, mid, h)) {
                ans = Math.min(ans, mid);
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        return ans;
    }
}
