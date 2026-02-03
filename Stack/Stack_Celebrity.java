import java.util.Scanner;
import java.util.Vector;
import java.util.Stack;

public class Stack_Celebrity {

    public static Boolean knows(Vector<Vector<Integer>> Vec,int a,int b)
    {
    if(Vec.get(a).get(b) == 1)
    {
        return true;
    }
    else {
        return false;
    }
    }





    public static int  Celebrity(Vector<Vector<Integer>> Vec , int n) {
        Stack<Integer> st = new Stack();

        for (int i = 0; i < n; i++) {
            st.push(i);
        }

        while (st.size() > 1) {
            int a = st.peek();
            st.pop();
            int b = st.peek();
            st.pop();

            if (knows(Vec, a, b)) {
                st.push(b);
            } else if (knows(Vec, b, a)) {
                st.push(a);
            }
        }
     int ans = st.peek();
            int Candidate = st.peek();

            boolean row = false;
            int rowCount = 0;

            for (int i = 0; i < n; i++) {
                if (Vec.get(Candidate).get(i) == 0) {
                    rowCount++;
                }
            }

            if (rowCount == n) {
                row = true;
            }

            Boolean col = false;
            int colCount = 0;

            for (int i = 0; i < n; i++) {
                if (Vec.get(i).get(Candidate) == 1) {
                    colCount++;
                }
            }
            if (colCount == n - 1) {
                col = true;
            }

            if ((row == true) && (col == true)) {
                return ans;
            } else {
                return -1;
            }


        }


        public static void main (String[]args)
        {
            Vector<Vector<Integer>> Vec = new Vector<>();

            Scanner sc = new Scanner(System.in);
            int row = sc.nextInt();
            int col = sc.nextInt();
            for (int i = 0; i < row; i++) {
                Vector<Integer> temp = new Vector<>();
                System.out.println((i + 1) + " row ");
                for (int j = 0; j < col; j++) {
                    temp.add(sc.nextInt());
                }
                Vec.add(temp);
            }

            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    System.out.print(Vec.get(i).get(j) + " ");
                }
                System.out.println();
            }

            System.out.println(Celebrity(Vec,row));

        }
    }


