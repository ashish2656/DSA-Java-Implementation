import java.util.Scanner;
import java.util.Vector;

class RecursionProblems {

    public static Boolean BinarySerrch(Vector<Integer> Vec,int key,int s,int e)
    {
        if(s>e)
        {
            return false;
        }
        int mid=s + (e-s/2);
        if(Vec.get(mid)==key)
        {
            return true;
        }
        else if(Vec.get(mid)<key)
        {
            return BinarySerrch(Vec,key,mid + 1,e);
        }
        else
        {
            return BinarySerrch(Vec,key,s,mid-1);
        }
    }
    public static boolean linear_search(Vector<Integer> V, int key, int size) {
        if (size == 0) {
            return false; // Element not found
        } else if (V.get(0) == key) {
            return true; // Element found
        } else {
            return linear_search(new Vector<>(V.subList(1, size)), key, size - 1);
        }
    }
    public static int fibonacci(int x) {
        if (x == 0) {
            return 0;
        } else if (x == 1) {
            return 1;
        }
        return fibonacci(x - 1) + fibonacci(x - 2);
    }

    public static int countStairs(int stairs) {
        if (stairs == 0) {
            return 0;
        } else if (stairs == 1) {
            return 1;
        }
        return countStairs(stairs - 1) + countStairs(stairs - 2);
    }

    public static boolean isSorted(Vector<Integer> vec, int size) {
        // Base cases
        if (size == 0 || size == 1) {
            return true; // An empty or single element vector is sorted
        }

        // Check if the first two elements are in non-decreasing order
        if (vec.get(0) > vec.get(1)) {
            return false; // Not sorted if the first element is greater than the second
        } else {
            // Recursively check the rest of the vector
            return isSorted(new Vector<>(vec.subList(1, size)), size - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("Please enter the number:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        System.out.println("Select the choice:");
        System.out.println("1. Fibonacci series");
        System.out.println("2. Count stairs");
        System.out.println("3. Check if array is sorted or not");
        System.out.println("4. Linear serch with recursion");
        System.out.println("5.  Bisnry seach with recursion");

        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.println("Here is your Fibonacci number:");
                int fibResult = fibonacci(a);
                System.out.println(fibResult);
                break;
            case 2:
                System.out.println("Here is your count stairs result:");
                int stairsResult = countStairs(a);
                System.out.println(stairsResult);
                break;
            case 3:
                System.out.println("Please enter the size of Vector:");
                int n = sc.nextInt();
                System.out.println("Enter the Vector elements:");
                Vector<Integer> V = new Vector<>();
                for (int i = 0; i < n; i++) {
                    V.add(sc.nextInt());
                }
                System.out.println("Is your Vector sorted? " + isSorted(V, n));
                break;
            case 4:
                System.out.println("pleas enter the the Vecotor size");
                int s=sc.nextInt();
                System.out.println("pleas enter the Vector elemnt");
                Vector<Integer> Vec=new Vector<>();
                for (int i=0;i<s;i++)
                {
                    Vec.add(sc.nextInt());
                }
                System.out.println("enter the key");
                int k=sc.nextInt();
                System.out.println("your element is presnt in vector for"+linear_search(Vec,k,s));
            case 5:
                System.out.println("enter the size of array");
                int l=sc.nextInt();
                System.out.println("enter the array elemnt");
                Vector<Integer> Ve = new Vector<>();
                for (int i=0;i<l;i++)
                {
                    Ve.add(sc.nextInt());
                }
                System.out.println("Enter the key");
                int ke = sc.nextInt();
                System.out.println("here is your key outpu for "+ BinarySerrch(Ve,ke,0,l-1));
                default:
                System.out.println("Invalid choice!");
                break;
        }
    }
}
