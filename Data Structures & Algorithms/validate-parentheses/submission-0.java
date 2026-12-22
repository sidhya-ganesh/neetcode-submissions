class Solution {
    public boolean isValid(String s) {
        //initialize Stack to hold the chars:
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '{' || c == '(' || c == '[') {
                stack.push(c);
            }
            if (c == '}' || c == ')' || c == ']') {
                if (stack.size() == 0) {
                    return false;
                }
                else {
                    char removed = stack.pop();
                    if (c == '}' && removed != '{') {
                        return false;
                    }
                    else if (c == ')' && removed != '(') {
                        return false;
                    }
                    else if (c == ']' && removed != '[') {
                        return false;
                    }
                }
            }
        }
        return stack.isEmpty();
    }
}