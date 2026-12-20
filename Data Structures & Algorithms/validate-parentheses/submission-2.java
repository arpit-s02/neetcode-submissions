class Solution {
    public boolean isValid(String s) {
        Stack<Character> openingBrackets = new Stack<>();
        HashMap<Character, Character> closeToOpen = new HashMap<>();
        closeToOpen.put(')', '(');
        closeToOpen.put('}', '{');
        closeToOpen.put(']', '[');

        for(int i = 0; i < s.length(); i++) {
            if(closeToOpen.containsKey(s.charAt(i))) {
                if(openingBrackets.empty() || openingBrackets.peek() != closeToOpen.get(s.charAt(i))) {
                    return false;
                }

                openingBrackets.pop();
                continue;
            }

            openingBrackets.push(s.charAt(i));
        }

        return openingBrackets.empty();
    }
}
