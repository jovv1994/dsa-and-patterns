
/**
 * Searches for a target value in a sorted array using binary search.
 *
 * Pattern: Binary Search
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * @param nums the sorted input integer array
 * @param target the value to search for
 * @return the index of the target if found, or -1 otherwise
 */
public class BasicBinarySearch {
    public static int binarySearch(int[] nums, int target) {
        int start = 0, last = nums.length - 1;

        while(start <= last) {
            int pivot = start + (last - start) / 2;

            if(nums[pivot] < target) {
                start = pivot + 1;
            } else if(nums[pivot] > target) {
                last = pivot - 1;
            } else {
                return pivot;
            }
        }

        return -1;
}