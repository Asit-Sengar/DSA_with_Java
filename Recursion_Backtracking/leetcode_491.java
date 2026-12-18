
/*
    we need a set of List<Integer> to prevent inclusion of duplicates in the 
    final list
 */
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void helper(int[] nums, int index, List<Integer> list, HashSet<List<Integer>> set) {
        if (index >= nums.length) {// base case
            return;
        }
        for (int i = index; i < nums.length; i++) {
            if (list.size() == 0 || nums[i] >= list.get(list.size() - 1)) {
                list.add(nums[i]);
                if (list.size() >= 2) {
                    set.add(new ArrayList<>(list));
                }
                helper(nums, i + 1, list, set);
                list.remove(list.size() - 1);
            }
        }
    }

    public List<List<Integer>> findSubsequences(int[] nums) {
        HashSet<List<Integer>> set = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        int index = 0;
        helper(nums, index, list, set);
        List<List<Integer>> answer = new ArrayList<>(set);
        return answer;
    }
}