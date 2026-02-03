import java.sql.SQLOutput;
import java.util.Collections;
import java.util.Scanner;
import java.util.Vector;

class logic5 {
    public static Vector<Integer> Reverse_an_array(Vector<Integer> a) {
        Collections.reverse(a);
        return a;
    }

    public static Vector<Integer> Merge_2_sorted(Vector<Integer> Arr1, Vector<Integer> Arr2) {
        int i = 0, j = 0;
        Vector<Integer> T = new Vector<>();

        while (i < Arr1.size() && j < Arr2.size()) {
            if (Arr1.get(i) < Arr2.get(j)) {
                T.add(Arr1.get(i));
                i++;
            } else {
                T.add(Arr2.get(j));
                j++;
            }
        }

        while (i < Arr1.size()) {
            T.add(Arr1.get(i));
            i++;
        }

        while (j < Arr2.size()) {
            T.add(Arr2.get(j));
            j++;
        }

        return T;
    }
    public static Vector move_zeros(Vector<Integer> a)
    {
        int i=0;
        for(int j=0;j<a.size();j++)
        {
            if(a.indexOf(j)!= 0)
            {
                Collections.swap(a,j,i);
                i++;
            }
        }
        return a;
     
    }

}

public class ArrayProblemsTwo extends logic5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt user for the size of the first array and its elements
        System.out.println("Please enter the size of the first array and its elements:");
        int n = sc.nextInt();
        Vector<Integer> Vec = new Vector<>(n);
        System.out.println("Please enter the elements of the first array:");
        for (int i = 0; i < n; i++) {
            Vec.add(sc.nextInt());
        }

        // Prompt user to select an option
        System.out.println("Please select the option:");
        System.out.println("1. For reversing the array");
        System.out.println("2. Merge 2 sorted arrays");
        System.out.println("3. is for move zeros");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                // Option 1: Reverse the array Vec
                System.out.println("Here is your reversed array:");
                System.out.println(Reverse_an_array(Vec));
                break;
            case 2:
                // Option 2: Merge Vec with another sorted array b
                System.out.println("Please enter the size of the second sorted array:");
                int m = sc.nextInt();
                Vector<Integer> b = new Vector<>(m);
                System.out.println("Please enter the elements of the second sorted array:");
                for (int i = 0; i < m; i++) {
                    b.add(sc.nextInt());
                }
                System.out.println("Here is your merged array:");
                System.out.println(Merge_2_sorted(Vec, b));
                break;
            case 3:
                System.out.println("here is your moved zeros vector");
                System.out.println(move_zeros(Vec));
                break;
        }

        sc.close();
    }
}