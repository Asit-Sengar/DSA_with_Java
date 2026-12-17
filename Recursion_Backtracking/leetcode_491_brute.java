
//here we are using classic recursion backtracking to generate 
//subarrays
import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void helper(int[] nums, int index, List<Integer> list, List<List<Integer>> answer) {
        if (index >= nums.length) {// base case
            return;
        }
        for (int i = index; i < nums.length; i++) {
            if (list.size() == 00 || nums[index] >= list.get(list.size() - 1)) {
                list.add(nums[i]);
            }
            if (!answer.contains(list) && list.size() >= 2) {
                answer.add(new ArrayList<>(list));
            }
            helper(nums, i + 1, list, answer);
            if (list.size() > 0) {
                list.remove(list.size() - 1);
            }
        }
    }

    public List<List<Integer>> findSubsequences(int[] nums) {
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> answer = new ArrayList<>();
        int index = 0;
        helper(nums, index, list, answer);
        return answer;
    }
}
