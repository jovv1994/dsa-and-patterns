
/**
 * Finds the first and last positions of a target value in a sorted array
 * containing duplicate elements.
 *
 * Pattern: Binary Search (Boundary Search)
 *
 * Time Complexity: O(n) in the worst case for this implementation
 * Space Complexity: O(1)
 *
 * @param nums the sorted input integer array
 * @param target the value whose first and last positions must be found
 * @return an array containing the first and last positions of the target,
 *         or {-1, -1} if the target is not found
 */
public class FindFirstLastPositionElement {

    public static int[] solve(int[] nums, int target) {
        int start = 0, last = nums.length - 1;
        int[] indexes = new int[]{-1,-1};

        while(start <= last) {
            int pivot = start + (last - start) / 2;

            if(nums[pivot] < target) {
                start = pivot + 1;
            } else if(nums[pivot] > target) {
                last = pivot - 1;
            } else {
                int leftLast = pivot - 1;
                int rightStart = pivot + 1;

                while(nums[start] != target) {
                    int leftPivot = start + (leftLast - start) / 2;

                    if(nums[leftPivot] < target) {
                        start = leftPivot + 1;
                    } else if(nums[leftPivot] > target) {
                        leftLast = leftPivot - 1;}
                    else {
                        if(nums[start] != target) {
                            leftLast = leftPivot - 1;
                        }
                    }
                }

                while(nums[last] != target) {
                    int rigthPivot = rightStart + (last - rightStart) / 2;
                    if(nums[rigthPivot] < target) {
                        rightStart = rigthPivot + 1;
                    } else if(nums[rigthPivot] > target) {
                        last = rigthPivot - 1;}
                    else {
                        if(nums[last] != target) {
                            rightStart = rigthPivot + 1;
                        }
                    }
                }

                indexes[0] = start;
                indexes[1] = last;

                return indexes;
            }
        }

        return indexes;
    }
}