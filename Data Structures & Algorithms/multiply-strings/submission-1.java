class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int[] result = new int[num1.length() + num2.length()];
        num1 = new StringBuilder(num1).reverse().toString();
        num2 = new StringBuilder(num2).reverse().toString();

        for(int i = 0; i < num1.length(); i++) {
            for(int j = 0; j < num2.length(); j++) {
                int position = i + j;
                int product = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int value = product + result[position];

                result[position] = value % 10;
                if (value / 10 > 0) {
                    result[position + 1] += value / 10;
                }
            }
        }

        StringBuilder ans = new StringBuilder("");

        for(int i = result.length - 1; i >= 0; i--) {
            if(ans.length() == 0 && result[i] == 0) continue;
            
            ans.append((char) (result[i] + '0'));
        }

        return ans.toString();
    }
}
