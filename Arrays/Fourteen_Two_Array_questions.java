import java.util.Scanner;
import java.util.Vector;

class Logic10 {
    public static Vector<Vector<Integer>> printLikeWave(Vector<Vector<Integer>> vec, int R, int C) {
        Vector<Vector<Integer>> Ve = new Vector<>();
        for (int j = 0; j < C; j++) { // Iterate over columns
            Vector<Integer> column = new Vector<>();
            if (j % 2 == 0) { // For even indexed columns (top to bottom)
                for (int i = 0; i < R; i++) {
                    column.add(vec.get(i).get(j));
                }
            } else { // For odd indexed columns (bottom to top)
                for (int i = R - 1; i >= 0; i--) {
                    column.add(vec.get(i).get(j));
                }
            }
            Ve.add(column);
        }
        return Ve;
    }

    public static Vector<Integer> Spiralorder(Vector<Vector<Integer>> vec) {
        Vector<Integer> ans = new Vector<>();
        int row = vec.size();
        int col = vec.get(0).size();

        int total = row * col;

        int startingRow = 0;
        int endingRow = row - 1;
        int startingCol = 0;
        int endingCol = col - 1;

        while (startingRow <= endingRow && startingCol <= endingCol) {

            // Traverse from left to right along the starting row
            for (int i = startingCol; i <= endingCol; i++) {
                ans.add(vec.get(startingRow).get(i));
            }
            startingRow++;

            // Traverse from top to bottom along the ending column
            for (int i = startingRow; i <= endingRow; i++) {
                ans.add(vec.get(i).get(endingCol));
            }
            endingCol--;

            // Traverse from right to left along the ending row (if exists)
            if (startingRow <= endingRow) {
                for (int i = endingCol; i >= startingCol; i--) {
                    ans.add(vec.get(endingRow).get(i));
                }
                endingRow--;
            }

            // Traverse from bottom to top along the starting column (if exists)
            if (startingCol <= endingCol) {
                for (int i = endingRow; i >= startingRow; i--) {
                    ans.add(vec.get(i).get(startingCol));
                }
                startingCol++;
            }
        }

        return ans;
    }

}

public class Fourteen_Two_Array_questions extends Logic10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of rows (a) and columns (b) for the vector
        System.out.println("Please enter the number of rows and columns:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Input elements for the vector
        System.out.println("Please enter the elements for the vector:");
        Vector<Vector<Integer>> Vec = new Vector<>();
        for (int i = 0; i < a; i++) {
            Vector<Integer> row = new Vector<>();
            for (int j = 0; j < b; j++) {
                row.add(sc.nextInt());
            }
            Vec.add(row);
        }

        // Select an option
        System.out.println("Please select an option:");
        System.out.println("1. Print wave pattern");
        System.out.println("2. Print spiral pattern");

        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                System.out.println("Here is your wave pattern:");

                // Call printLikeWave with R = a (number of rows) and C = b (number of columns)
                Vector<Vector<Integer>> C = Logic10.printLikeWave(Vec, a, b);

                // Print the wave pattern column-wise
                for (int i = 0; i < a; i++) { // Iterate over rows
                    for (int j = 0; j < b; j++) { // Iterate over columns
                        System.out.print(C.get(j).get(i) + " "); // Print column-wise
                    }
                }
                System.out.println(); // Move to the next line after printing
                break;
            case 2:
                System.out.println("Here is your spiral pattern:");
                System.out.println(Spiralorder(Vec));
                break;
            default:
                System.out.println("Invalid option selected");
        }
    }
}
    