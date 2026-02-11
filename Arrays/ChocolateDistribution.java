import java.util.Arrays;

public class ChocolateDistribution {
    public static int minDiff(int[] arr, int m) {
        if (m == 0 || arr.length == 0) return 0;
        Arrays.sort(arr);
        if (m > arr.length) return -1;
        int diff = Integer.MAX_VALUE;
        for (int i = 0; i + m - 1 < arr.length; i++) {
            diff = Math.min(diff, arr[i + m - 1] - arr[i]);
        }
        return diff;
    }
}
