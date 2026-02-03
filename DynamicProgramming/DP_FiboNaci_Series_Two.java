import java.util.*;

public class DP_FiboNaci_Series_Two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Vector<Integer> dp = new Vector<>(Collections.nCopies(n + 1, 0)); // Initialize with size n+1, all 0s

        dp.set(0, 0); // Set base cases
        if (n > 0) dp.set(1, 1);

        for (int i = 2; i <= n; i++) {
            dp.set(i, dp.get(i - 1) + dp.get(i - 2));
        }

        System.out.println(dp.get(n));
    }
}