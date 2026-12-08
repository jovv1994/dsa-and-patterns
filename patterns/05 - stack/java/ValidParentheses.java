/**
 * Check if the parenthesis are correctly balance and closed.
 *
 * Pattern: Stack
 *
 * Time Complexity: O(1)
 * Space Complexity: O(n)
 *
 * @param input the input String
 * @return true or false
 */
import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParentheses {
    
    public static boolean solveWithArray(String input) {
        char[] stack = new char[input.length()];
        int top = -1;

        if((input.length() % 2) != 0) {
            return false;
        }

        for(int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if(c == '(' || c == '[' || c == '{') {
                stack[++top] = c;
            } else if (c == ')' || c == ']' || c == '}') {
                if(top == -1) {
                    return false;
                }

                char open = stack[top];

                if(c == ')' && open != '(' ||
                   c == ']' && open != '[' ||
                   c == '}' && open != '{') {
                    return false;
                } else {
                    top--;
                }
            }
        }

        return true;
    }

    public static boolean solveWithDeque(String input) {

        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if(c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if(stack.isEmpty()) {
                    return false;
                }

                char open = stack.pop();

                if(c == ')' && open != '(' ||
                   c == ']' && open != '[' ||
                   c == '}' && open != '{') {
                    return false;
                }
            }
        }

        return stack.isEmpty();

    } 
}