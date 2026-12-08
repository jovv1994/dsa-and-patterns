
/**
 * Finds the number of days until a warmer temperature for each day.
 * If there is no future day with a warmer temperature, the value is 0.
 *
 * Pattern: Monotonic Stack (Decreasing)
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * @param input the array of daily temperatures
 * @return an array where each element represents the number of days until
 *         a warmer temperature
 */

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.ArrayList;

public class DailyTemperatures {
    
    public static int[] solveWithDeque(int[] input) {

        Deque<Integer> stack = new ArrayDeque<>();
        int[] days = new int[input.length];

        for(int i = 0; i < input.length; i++) {
            int currentTemp = input[i];
            
            while(!stack.isEmpty() && (currentTemp > input[stack.peek()])) {
                int day = stack.pop();
                days[day] = i - day;
            }

            stack.push(i);
        }

        return days;
    }
}
