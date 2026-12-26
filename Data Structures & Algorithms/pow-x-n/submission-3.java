class Solution {
    public double myPow(double x, int n) {
        if(x == 0 || x == 1) return x;

        if(x == -1.0) return n % 2 == 0 ? 1.0 : -1.0;

        if(n == 0) return 1;

        if(n == Integer.MIN_VALUE) return 0;

        double ans = 1.0;

        for(int i = 0; i < Math.abs(n); i++) {
            ans *= x;
        }

        return n > 0 ? ans : (1.0 / ans);
    }
}
