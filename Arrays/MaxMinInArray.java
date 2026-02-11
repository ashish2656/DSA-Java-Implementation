public class MaxMinInArray {
    public static int[] maxMin(int[] arr) {
        if (arr.length == 0) return new int[0];
        int min = arr[0], max = arr[0];
        for (int v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        return new int[]{max, min};
    }
}
