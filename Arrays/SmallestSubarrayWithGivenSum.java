public class SmallestSubarrayWithGivenSum {
    public static int smallestSubarray(int[] arr, int target) {
        int minLen = Integer.MAX_VALUE;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (sum > target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= arr[left++];
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
