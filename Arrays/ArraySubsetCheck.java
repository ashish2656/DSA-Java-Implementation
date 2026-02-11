import java.util.HashSet;
import java.util.Set;

public class ArraySubsetCheck {
    public static boolean isSubset(int[] a, int[] b) {
        Set<Integer> set = new HashSet<>();
        for (int v : a) set.add(v);
        for (int v : b) if (!set.contains(v)) return false;
        return true;
    }
}
