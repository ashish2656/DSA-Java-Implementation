import java.util.Stack;
import java.util.Vector;
import java.util.Arrays;

public class Stack_Question_three {

    public static Vector<Integer> nextSmallestInteger(Vector<Integer> vec, int n) {
        Stack<Integer> st = new Stack<>();
        Vector<Integer> v = new Vector<>(n);

        // Traverse from end to start
        for (int i = n - 1; i >= 0; i--) {
            int curr = vec.get(i);

            // Maintain stack: pop elements while they are greater than or equal to the current element
            while (!st.isEmpty() && st.peek() >= curr) {
                st.pop();
            }

            // Add the next smallest integer to the result
            if (st.isEmpty()) {
                v.add(-1); // No smaller element found
            } else {
                v.add(st.peek());
            }

            // Push the current element onto the stack
            st.push(curr);
        }
        return v;
    }
        public static void main (String[] args)
       {
           Vector<Integer> V = new Vector<>(Arrays.asList(4, 2, 5, 3, 1));

           V= nextSmallestInteger(V,V.size());
           System.out.println(V);

           }
}
