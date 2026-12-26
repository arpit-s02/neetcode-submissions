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
        Set<Integer> set = new HashSet<>();
        int num = n;
        set.add(num);

        while(num != 1) {
            num = getDigitsSquareSum(num);

            if(set.contains(num)) {
                return false;
            }

            set.add(num);
        }

        return true;
    }
}
