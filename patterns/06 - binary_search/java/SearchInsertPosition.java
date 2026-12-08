
/**
 * Finds the index where a target value should be inserted into a sorted array
 * to maintain its sorted order. If the target already exists, returns its index.
 *
 * Pattern: Binary Search (Insertion Position)
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * @param nums the sorted input integer array
 * @param target the value to search for or insert
 * @return the index of the target or its insertion position
 */
public class SearchInsertPosition {
    public static int solve(int[] nums, int target) {
        int start = 0, last = nums.length - 1, pivot = 0;

        if(nums.length == 0) {
            return 0;
        }

        while(start <= last) {
            pivot = start + (last - start) / 2;

            if(nums[pivot] < target) {
                start = pivot + 1;
            } else if(nums[pivot] > target) {
                last = pivot - 1;
            } else {
                return pivot;
            }
        }

        if(target > nums[pivot]) {
            return pivot + 1;
        } else {
            return pivot;
        }
    }
}