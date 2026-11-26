package playground.leetcode3;

import java.util.Arrays;

public class MaximizeConsecutiveElementsinanArrayAfterModification {
    int[] nums;

    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        int res = 0;
        for (int i = 0; i < nums.length; i++) {

        }
        return res;
    }

    public int solve(int currentPos, int next) {
        if (currentPos == nums.length) {
            return 0;
        }
        if (nums[currentPos] + 1 != next) {
            return 0;
        }
        return 0;


    }


}
