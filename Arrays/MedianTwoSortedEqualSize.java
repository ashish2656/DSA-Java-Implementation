public class MedianTwoSortedEqualSize {
    public static double median(int[] a, int[] b) {
        int n = a.length;
        int i = 0, j = 0;
        int m1 = -1, m2 = -1;
        for (int count = 0; count <= n; count++) {
            if (i == n) {
                m1 = m2;
                m2 = b[0];
                break;
            } else if (j == n) {
                m1 = m2;
                m2 = a[0];
                break;
            }
            if (a[i] <= b[j]) {
                m1 = m2;
                m2 = a[i++];
            } else {
                m1 = m2;
                m2 = b[j++];
            }
        }
        return (m1 + m2) / 2.0;
    }
}
