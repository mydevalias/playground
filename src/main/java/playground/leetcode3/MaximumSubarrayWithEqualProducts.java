package playground.leetcode3;

public class MaximumSubarrayWithEqualProducts {

    public int maxLength(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            int prod = nums[i];
            int gcd = nums[i];
            int lcm = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                prod = prod * nums[j];
                gcd = gcd(gcd, nums[j]);
                lcm = lcm(lcm, nums[j], gcd(lcm, nums[j]));
                if (prod == gcd * lcm) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }
        return res;
    }

    private int gcd(int a, int b) {
        int tmp = 1;
        while (b != 0) {
            tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }

    public static int lcm(int a, int b, int gcd) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs((a / gcd) * b);
    }
}
