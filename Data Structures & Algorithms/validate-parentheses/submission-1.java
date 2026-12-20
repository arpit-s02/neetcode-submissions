class Solution {
    public boolean isValid(String s) {
        Stack<Character> openingBrackets = new Stack<>();

        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[') {
                openingBrackets.push(s.charAt(i));
                continue;
            }

            if(openingBrackets.empty()) {
                return false;
            }
            
            if(s.charAt(i) == ')' && openingBrackets.peek() != '(') {
                return false;
            }

            if(s.charAt(i) == '}' && openingBrackets.peek() != '{') {
                return false;
            }

            if(s.charAt(i) == ']' && openingBrackets.peek() != '[') {
                return false;
            }

            openingBrackets.pop();
            
        }

        return openingBrackets.empty();
    }
}
