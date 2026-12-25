class Solution {
    public int findClosestNumber(int[] nums) {
        int min = Integer.MAX_VALUE;
        int temp = Integer.MIN_VALUE;
        int answer = 0;
        for (int i = 0; i < nums.length; i++) {
            if (Math.abs(nums[i]) < min) {
                answer = nums[i];
                min = Math.abs(nums[i]);
                temp = nums[i];
            } else if (Math.abs(nums[i]) == min && nums[i] > temp) {
                answer = nums[i];
                temp = nums[i];
            }
        }
        return answer;
    }
}