import java.util.Scanner;
import java.util.Vector;

public class maximum_binary_matrix_area {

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



    }



}
