
/**
 * Searches for a target value in a sorted array that has been rotated
 * at an unknown pivot, assuming all elements are distinct.
 *
 * Pattern: Binary Search (Rotated Sorted Array)
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * @param nums the rotated sorted integer array
 * @param target the value to search for
 * @return the index of the target if found, or -1 otherwise
 */
public class SearchRotatedSortedArray {

    public static int solve(int[] nums, int target) {
        int start = 0, last = nums.length - 1;

        while(start <= last) {
            int pivot = start + (last - start) / 2;

            if(nums[pivot] > target) {
                if((target >= nums[start] || nums[pivot] < nums[start] ) && target < nums[pivot]) {
                    last = pivot - 1;
                } else {
                    start = pivot + 1;
                }
            } else if(nums[pivot] < target) {
                if(target > nums[pivot] && (target <= nums[last] || nums[last] < nums[pivot])) {
                    start = pivot + 1;
                } else {
                    last = pivot - 1;
                }
            } else {
                return pivot;
            }
        }

        return -1;
    }
}