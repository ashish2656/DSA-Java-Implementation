import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ElementsMoreThanNByK {
    public static List<Integer> findElements(int[] arr, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int v : arr) {
            if (map.containsKey(v)) map.put(v, map.get(v) + 1);
            else if (map.size() < k - 1) map.put(v, 1);
            else {
                List<Integer> remove = new ArrayList<>();
                for (Map.Entry<Integer, Integer> e : map.entrySet()) {
                    if (e.getValue() == 1) remove.add(e.getKey());
                    else map.put(e.getKey(), e.getValue() - 1);
                }
                for (int key : remove) map.remove(key);
            }
        }
        for (int key : new ArrayList<>(map.keySet())) map.put(key, 0);
        for (int v : arr) if (map.containsKey(v)) map.put(v, map.get(v) + 1);
        List<Integer> res = new ArrayList<>();
        int threshold = arr.length / k;
        for (Map.Entry<Integer, Integer> e : map.entrySet()) if (e.getValue() > threshold) res.add(e.getKey());
        return res;
    }
}
