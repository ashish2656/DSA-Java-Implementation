import java.util.Scanner;
import java.util.Vector;
import java.util.Collections;

public class ArrayProblemsThree {

    // Method to rotate vector 'a' by 'k' positions
    public static Vector<Integer> rotateVector(Vector<Integer> a, int k) {
        int n = a.size();
        Vector<Integer> rotated = new Vector<>();
        for (int i = 0; i < n; i++) {
            rotated.add(a.get((i + k) % n));
        }
        return rotated;
    }

    public static boolean checkIfVectorIsSortedAndRotated(Vector<Integer> a) {
        int n = a.size();
        int c = 0;
        for (int i = 1; i < n; i++) {
            if (a.get(i - 1) > a.get(i)) {
                c++;
            }
        }
        return c <= 1;
    }
    public static Vector addTwoArrays(Vector<Integer> a,Vector<Integer> b)
    {
        int n=a.size();
        int m=b.size();
        int i=n-1;
        int j=m-1;
        Vector<Integer> ans=new Vector<>();
        int carry=0;
        while (i>=0 && j>=0) {
            int val1 = a.get(i);
            int val2 = b.get(j);

            int sum = val1 + val2 + carry;
            carry = sum / 10;
            sum = sum % 10;
            ans.add(sum);
            i--;
            j--;
        }
        while(i>=0)
        {
            int sum =  a.get(i) + carry;
            carry = sum / 10;
            sum = sum % 10;
            ans.add(sum);
            i--;
        }
        while(j>=0)
        {
            int sum =  b.get(j) + carry;
            carry = sum / 10;
            sum = sum % 10;
            ans.add(sum);
            i--;
        }
        while(carry != 0)
        {
            int sum = carry;
            carry = sum / 10;
            sum = sum % 10;
            ans.add(sum);
        }
        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        System.out.println("Please enter the size of vector and enter the elements:");
        Vector<Integer> vec = new Vector<>();
        Scanner sc = new Scanner(System.in);

        // Reading vector size and elements
        int size = sc.nextInt();
        System.out.println("Please enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            vec.add(sc.nextInt());
        }

        // Selecting the operation
        System.out.println("Please select the option:");
        System.out.println("1.k steps rotated array");
        System.out.println("check the array is rotated or not");
        System.out.println("add tow array values and create new array");
        int ch = sc.nextInt();

        switch (ch) {
            case 1: {
                System.out.println("Please enter the number of steps to rotate:");
                int steps = sc.nextInt();
                System.out.println("Here is your rotated vector:");
                Vector<Integer> rotatedVec = rotateVector(vec, steps);
                System.out.println(rotatedVec);
            }
            case 2: {
                System.out.println("Here is your answer: " + checkIfVectorIsSortedAndRotated(vec));
            }

            case 3: {
                System.out.println("pleas enter the second Vector to add");
                Vector<Integer> vec2 = new Vector<>();


                // Reading vector size and elements
                int siz = sc.nextInt();
                System.out.println("Please enter " + siz + " elements:");
                for (int i = 0; i < size; i++) {
                    vec2.add(sc.nextInt());
                }
                System.out.println("here is your array" + addTwoArrays(vec, vec2));
            }
            default:
                System.out.println("Invalid option");

                break; // Ensure to include break at the end of default case
        }

        sc.close();
    }
}