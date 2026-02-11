import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TripletSum {
    public static List<int[]> triplets(int[] arr, int target) {
        Arrays.sort(arr);
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < arr.length - 2; i++) {
            if (i > 0 && arr[i] == arr[i - 1]) continue;
            int l = i + 1, r = arr.length - 1;
            while (l < r) {
                int sum = arr[i] + arr[l] + arr[r];
                if (sum == target) {
                    res.add(new int[]{arr[i], arr[l], arr[r]});
                    l++;
                    r--;
                    while (l < r && arr[l] == arr[l - 1]) l++;
                    while (l < r && arr[r] == arr[r + 1]) r--;
                } else if (sum < target) l++; else r--;
            }
        }
        return res;
    }
}
