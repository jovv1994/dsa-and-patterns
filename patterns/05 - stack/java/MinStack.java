/**
 * Check the min value in the stack.
 *
 * Pattern: Stack
 *
 * Time Complexity: O(1)
 * Space Complexity: O(n)
 *
 * @param input the input String
 * @return min value
 */
import java.util.Deque;
import java.util.ArrayDeque;

public class MinStack {

    private static Deque<Integer> stack = new ArrayDeque<>();
    private static Deque<Integer> minStack = new ArrayDeque<>();

    public static void push(int in) {
        stack.push(in);

        if(minStack.isEmpty()) {
            minStack.push(in);
        } else if(in < minStack.peek()) {
            minStack.push(in);
        }
    }

    public static void pop() {
        if(!stack.isEmpty()) {
            if(stack.pop().equals(minStack.peek())) {
                minStack.pop();
            }
        }
    }

    public static int getMin() {
        return minStack.peek();
    }

    public static void main(String[] args) {
        push(5);
        System.out.println(getMin());
        push(3);
        System.out.println(getMin());
        push(7);
        System.out.println(getMin());
        push(2);
        System.out.println(getMin());
        pop();
        System.out.println(getMin());
        pop();
        System.out.println(getMin());
    }
}