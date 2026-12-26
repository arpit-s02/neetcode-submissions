class Solution {
    int getDigitsSquareSum(int num) {
        int result = 0;

        while(num > 0) {
            int digit = num % 10;
            result += digit * digit;
            num /= 10;
        }

        return result;
    }

    public boolean isHappy(int n) {
        int slow = n;
        int fast = getDigitsSquareSum(n);

        while(fast != 1) {
            if(slow == fast) return false;

            slow = getDigitsSquareSum(slow);
            fast = getDigitsSquareSum(fast);
            fast = getDigitsSquareSum(fast);
        }

        return true;
    }
}
