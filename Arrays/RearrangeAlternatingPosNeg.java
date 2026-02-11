public class RearrangeAlternatingPosNeg {
    public static void rearrange(int[] arr) {
        int n = arr.length;
        int i = 0, j = n - 1;
        while (i < j) {
            while (i < n && arr[i] < 0) i++;
            while (j >= 0 && arr[j] >= 0) j--;
            if (i < j) {
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        int pos = 0, neg = 0;
        while (neg < n && arr[neg] < 0) neg++;
        pos = neg;
        neg = 0;
        while (pos < n && neg < n) {
            int tmp = arr[neg];
            arr[neg] = arr[pos];
            arr[pos] = tmp;
            pos++;
            neg += 2;
        }
    }
}
