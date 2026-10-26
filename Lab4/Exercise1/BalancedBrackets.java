/**
 * BalancedBrackets.java
 *
 * Your Name:        Sinan Mert Saranç
 * Your Student ID:  250446002
 * Your Date:        26.10.2026
 */
public class BalancedBrackets {

    public static boolean isBalanced(String s) {
        BracketStack stack = new BracketStack();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char topChar = stack.pop();
                if (!isMatchingPair(topChar, ch)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static boolean isMatchingPair(char opening, char closing) {
        if (opening == '(' && closing == ')') {
            return true;
        }
        if (opening == '[' && closing == ']') {
            return true;
        }
        if (opening == '{' && closing == '}') {
            return true;
        }
        return false;
    }
}