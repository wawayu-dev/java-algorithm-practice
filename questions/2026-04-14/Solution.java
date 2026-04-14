import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Solution {

    /**
     * 在 nums 中寻找两个数，使它们的和等于 target，返回这两个数的下标。
     *
     * @param nums   输入数组
     * @param target 目标和
     * @return 两个下标（长度为 2）
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valueToIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            Integer j = valueToIndex.get(need);
            if (j != null) {
                return new int[] { j, i };
            }
            valueToIndex.put(nums[i], i);
        }

        throw new IllegalArgumentException("No solution for the given input.");
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums = { 2, 7, 11, 15 };
        int target = 9;

        int[] ans = solution.twoSum(nums, target);
        System.out.println(Arrays.toString(ans));
    }
}
