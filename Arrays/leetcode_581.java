/*
    we have to expand the left and right points of the subarray so that
    after sorting the subarray whole of the array must be sorted
 */
class Solution {
    public int findUnsortedSubarray(int[] nums) {

        int i = 0;
        int j = nums.length - 1;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        while (i < nums.length - 1 && nums[i] <= nums[i + 1] && i < j) {
            i++;
        }
        while (j > 0 && nums[j] >= nums[j - 1] && j > i) {
            j--;
        }
        for (int k = i; k <= j; k++) {
            min = Math.min(min, nums[k]);
            max = Math.max(max, nums[k]);
        }
        while (i > 0 && nums[i - 1] > min) {
            i--;
        }
        while (j < nums.length - 1 && nums[j + 1] < max) {
            j++;
        }
        if (i == j)
            return 0;
        return j - i + 1;
    }
}