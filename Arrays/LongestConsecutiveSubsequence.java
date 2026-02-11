import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSubsequence {
    public static int longest(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int v : nums) set.add(v);
        int best = 0;
        for (int v : set) {
            if (!set.contains(v - 1)) {
                int cur = v;
                int len = 1;
                while (set.contains(cur + 1)) {
                    cur++;
                    len++;
                }
                if (len > best) best = len;
            }
        }
        return best;
    }
}
