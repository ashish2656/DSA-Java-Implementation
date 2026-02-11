public class MinOperationsMakeArrayPalindrome {
    public static int minOperations(int[] arr) {
        int i = 0, j = arr.length - 1;
        int ops = 0;
        int left = arr[i], right = arr[j];
        while (i < j) {
            if (left == right) {
                i++;
                j--;
                if (i < j) {
                    left = arr[i];
                    right = arr[j];
                }
            } else if (left < right) {
                i++;
                left += arr[i];
                ops++;
            } else {
                j--;
                right += arr[j];
                ops++;
            }
        }
        return ops;
    }
}
