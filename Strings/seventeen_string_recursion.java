import java.util.Vector;
import java.util.Scanner;
import java.lang.String;
import java.util.Collections;


class logic17 {
    public static void solve(Vector<Vector<Integer>> V, int index, Vector<Integer> output, Vector<Integer> nums, int n) {
        if (index >= n) {
            V.add(new Vector<>(output));
            return;
        }
        solve(V, index + 1, output, nums, n);

        int elemnet = nums.get(index);
        output.add(elemnet);
        solve(V, index + 1, new Vector<>(output), nums, n);
        output.remove(output.size() - 1);
    }

    public static void solve2(String s, StringBuilder output, int index, Vector<String> ans) {
        if (index >= s.length()) {
            ans.add(new String(output));
            return;
        }

        solve2(s, new StringBuilder(output), index + 1, ans);

        char element = s.charAt(index);
        output.append(element);
        solve2(s, new StringBuilder(output), index + 1, ans);
        output.deleteCharAt(output.length() - 1);

    }

    public static void Permutations_in_array(Vector<Integer> output, int index, Vector<Vector<Integer>> ans) {

        if (index >= output.size()) {
            ans.add(new Vector<>(output));
            return;
        }


        for (int i = index; i < output.size(); i++) {
            Collections.swap(output, index, i);
            Permutations_in_array(output, index + 1, ans);
            Collections.swap(output, index, i);

        }
    }
}

    public class seventeen_string_recursion extends logic17 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("pleas enter the choice 1.subset of the array 2. subsequences of string 3.permutations in arary");
            int ch = sc.nextInt();


            switch (ch) {
                case 1: {
                    System.out.println("enter the size of Vector");
                    int n = sc.nextInt();
                    System.out.println("enter the Vector");

                    Vector<Integer> Vec = new Vector<>();
                    for (int i = 0; i < n; i++) {
                        Vec.add(sc.nextInt());
                    }
                    Vector<Vector<Integer>> A = new Vector<>();
                    Vector<Integer> output = new Vector<>();
                    int index = 0;
                    solve(A, index, output, Vec, n);
                    System.out.println(A);
                }
                case 2: {
                    System.out.println("pleas enter the string");
                    String s = sc.next();
                    StringBuilder sb = new StringBuilder();
                    Vector<String> ans = new Vector<>();
                    int index = 0;
                    solve2(s, sb, index, ans);
                    System.out.println(ans);
                }
                case 3: {
                    System.out.println("ples enter the size of Vector");
                    int n=sc.nextInt();
                    Vector<Integer> output = new Vector<>();
                    for (int i=0;i<n;i++) {
                        output.add(sc.nextInt());
                    }
                    int index = 0;
                    Vector<Vector<Integer>> ans = new Vector<>();
                   Permutations_in_array(output,index,ans);
                    System.out.println(ans);

                }
            }
        }
    }



