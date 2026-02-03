import java.util.*;

public class DP_FiboNaci_Series {
    public static int fib(int n, Vector<Integer> dp) {
        if (n <= 1) {
            return n;
        }
        if (dp.get(n) != -1) {
            return dp.get(n);
        }
        dp.set(n, fib(n - 1, dp) + fib(n - 2, dp)); // Use set() instead of add()
        return dp.get(n);
    }

    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        Vector<Integer> dp = new Vector<>();
        for (int i = 0; i <= n; i++) {
            dp.add(-1);
        }
        System.out.println(fib(n, dp));
    }
}