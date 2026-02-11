public class MaximumProductSubarray {
    public static int maxProduct(int[] nums) {
        int max = nums[0], min = nums[0], ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int v = nums[i];
            if (v < 0) {
                int tmp = max;
                max = min;
                min = tmp;
            }
            max = Math.max(v, max * v);
            min = Math.min(v, min * v);
            if (max > ans) ans = max;
        }
        return ans;
    }
}
