public class ThreeWayPartition {
    public static void partition(int[] arr, int low, int high) {
        int start = 0, end = arr.length - 1, i = 0;
        while (i <= end) {
            if (arr[i] < low) {
                int tmp = arr[start];
                arr[start] = arr[i];
                arr[i] = tmp;
                start++;
                i++;
            } else if (arr[i] > high) {
                int tmp = arr[end];
                arr[end] = arr[i];
                arr[i] = tmp;
                end--;
            } else {
                i++;
            }
        }
    }
}
