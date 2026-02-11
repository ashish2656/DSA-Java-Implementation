public class CountInversions {
    public static long count(int[] arr) {
        int[] tmp = new int[arr.length];
        return mergeSort(arr, tmp, 0, arr.length - 1);
    }

    private static long mergeSort(int[] arr, int[] tmp, int l, int r) {
        if (l >= r) return 0;
        int m = (l + r) / 2;
        long inv = mergeSort(arr, tmp, l, m) + mergeSort(arr, tmp, m + 1, r);
        inv += merge(arr, tmp, l, m, r);
        return inv;
    }

    private static long merge(int[] arr, int[] tmp, int l, int m, int r) {
        int i = l, j = m + 1, k = l;
        long inv = 0;
        while (i <= m && j <= r) {
            if (arr[i] <= arr[j]) {
                tmp[k++] = arr[i++];
            } else {
                tmp[k++] = arr[j++];
                inv += m - i + 1;
            }
        }
        while (i <= m) tmp[k++] = arr[i++];
        while (j <= r) tmp[k++] = arr[j++];
        for (i = l; i <= r; i++) arr[i] = tmp[i];
        return inv;
    }
}
