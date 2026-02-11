import java.util.HashSet;
import java.util.Set;

public class SubarrayWithZeroSum {
    public static boolean hasZeroSumSubarray(int[] arr) {
        Set<Integer> set = new HashSet<>();
        int sum = 0;
        for (int v : arr) {
            sum += v;
            if (sum == 0 || set.contains(sum)) return true;
            set.add(sum);
        }
        return false;
    }
}
