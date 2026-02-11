public class MinSwapsBringKTogether {
    public static int minSwaps(int[] arr, int k) {
        int good = 0;
        for (int v : arr) if (v <= k) good++;
        if (good <= 1) return 0;
        int cur = 0;
        for (int i = 0; i < good; i++) if (arr[i] <= k) cur++;
        int maxGood = cur;
        for (int i = good; i < arr.length; i++) {
            if (arr[i] <= k) cur++;
            if (arr[i - good] <= k) cur--;
            if (cur > maxGood) maxGood = cur;
        }
        return good - maxGood;
    }
}
