import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LargeFactorial {
    public static List<Integer> factorial(int n) {
        List<Integer> digits = new ArrayList<>();
        digits.add(1);
        for (int x = 2; x <= n; x++) {
            int carry = 0;
            for (int i = 0; i < digits.size(); i++) {
                int prod = digits.get(i) * x + carry;
                digits.set(i, prod % 10);
                carry = prod / 10;
            }
            while (carry > 0) {
                digits.add(carry % 10);
                carry /= 10;
            }
        }
        Collections.reverse(digits);
        return digits;
    }
}
