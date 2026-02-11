public class MergeSortedArraysWithoutExtraSpace {
    public static void merge(int[] a, int[] b) {
        int n = a.length, m = b.length;
        int gap = (n + m + 1) / 2;
        while (gap > 0) {
            int i = 0, j = gap;
            while (j < n + m) {
                int ai = (i < n) ? a[i] : b[i - n];
                int aj = (j < n) ? a[j] : b[j - n];
                if (ai > aj) {
                    if (i < n && j < n) {
                        int tmp = a[i];
                        a[i] = a[j];
                        a[j] = tmp;
                    } else if (i < n) {
                        int tmp = a[i];
                        a[i] = b[j - n];
                        b[j - n] = tmp;
                    } else {
                        int tmp = b[i - n];
                        b[i - n] = b[j - n];
                        b[j - n] = tmp;
                    }
                }
                i++;
                j++;
            }
            if (gap == 1) gap = 0; else gap = (gap + 1) / 2;
        }
    }
}
