import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PairsWithGivenSum {
    public static List<int[]> findPairs(int[] arr, int target) {
        Set<Integer> set = new HashSet<>();
        Set<String> seen = new HashSet<>();
        List<int[]> res = new ArrayList<>();
        for (int v : arr) {
            int needed = target - v;
            if (set.contains(needed)) {
                int a = Math.min(v, needed);
                int b = Math.max(v, needed);
                String key = a + ":" + b;
                if (!seen.contains(key)) {
                    res.add(new int[]{a, b});
                    seen.add(key);
                }
            }
            set.add(v);
        }
        return res;
    }
}
