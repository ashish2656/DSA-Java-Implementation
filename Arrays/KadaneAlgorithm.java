public class KadaneAlgorithm {
    public static int maxSubarraySum(int[] arr) {
        int maxSoFar = arr[0];
        int cur = arr[0];
        for (int i = 1; i < arr.length; i++) {
            cur = Math.max(arr[i], cur + arr[i]);
            if (cur > maxSoFar) maxSoFar = cur;
        }
        return maxSoFar;
    }
}
