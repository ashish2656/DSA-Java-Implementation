import java.util.ArrayList;
import java.util.List;

public class UnionIntersectionSortedArrays {
    public static List<Integer> union(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length || j < b.length) {
            int val;
            if (j == b.length || (i < a.length && a[i] < b[j])) {
                val = a[i++];
            } else if (i == a.length || b[j] < a[i]) {
                val = b[j++];
            } else {
                val = a[i];
                i++;
                j++;
            }
            if (res.isEmpty() || res.get(res.size() - 1) != val) res.add(val);
        }
        return res;
    }

    public static List<Integer> intersection(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) {
                if (res.isEmpty() || res.get(res.size() - 1) != a[i]) res.add(a[i]);
                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }
        return res;
    }
}
