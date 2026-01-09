import java.util.Stack;

public class ValidParentheses {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        char[] charArray = s.toCharArray();

        for (char c : charArray) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.empty()) return false;

                char closing = stack.pop();
                if (c == ')' && closing != '(') return false;
                if (c == '}' && closing != '{') return false;
                if (c == ']' && closing != '[') return false;
            }
        }

        return stack.empty();
    }
    public static void main(String[] args) {
        System.out.println(isValid("[()[]{}"));
    }
}
