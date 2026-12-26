class Solution {
    public double pow(double x, long n) {
        if(n == 0) return 1;

        if(x == 0) return 0;

        double extra = n % 2 == 0 ? 1 : x;

        double result = pow(x, n / 2);

        return extra * result * result;
    }

    public double myPow(double x, int n) {
        double result = pow(x, Math.abs((long) n));

        return n > 0 ? result : (1.0 / result);
    }
}
