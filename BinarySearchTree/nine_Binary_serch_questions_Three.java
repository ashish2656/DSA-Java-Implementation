import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

class Logic4 {
    public static boolean isPossible(int arr[], int size, int nostu, int m) {
        int stucount = 0;
        int pagesum = 0;

        for (int i = 0; i < size; i++) {
            if (pagesum + arr[i] <= m) {
                pagesum += arr[i];
            } else {
                stucount++;
                if (stucount >= nostu || arr[i] > m) {
                    return false;
                }
                pagesum = arr[i];
            }
        }
        return true;
    }

    public static int bookAllocation(int a[], int size, int n) {
        int s = 0;
        int sum = Arrays.stream(a).sum();
        int e = sum;
        int ans = -1;
        int mid;

        while (s <= e) {
            mid = s + (e - s) / 2;
            if (isPossible(a, size, n, mid)) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }

    public static boolean isPos(int stalls[], int g, int m, int si) {
        int cowcount = 1;
        int lastpos = stalls[0];
        for (int i = 0; i < si; i++) {
            if (stalls[i] - lastpos >= m) {
                cowcount++;
                if (cowcount == g) {
                    return true;
                }
                lastpos = stalls[i];
            }
        }
        return false;
    }

    public static int aggressiveCow(int a[], int size, int k) {
        int s = 0;
        int maxi = 0;
        for (int i = 0; i < size; i++) {
            maxi = Math.max(maxi, a[i]);
        }
        int e = maxi;
        int ans = -1;
        int mid;

        while (s <= e) {
            mid = s + (e - s) / 2;
            if (isPos(a, k, mid, size)) {
                ans = mid;
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return ans;
    }
}

public class nine_Binary_serch_questions_Three extends Logic4 {
    public static void main(String[] args) {
        System.out.println("Please enter the size and elements of an array");
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int arr[] = new int[s];

        System.out.println("Please enter the elements of the array");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Please select the choices");
        System.out.println("1. Book allocation method");
        System.out.println("2. Aggressive cow method");
        int ch = sc.nextInt();

        switch (ch) {
            case 1: {
                System.out.println("Please enter the number of students");
                int m = sc.nextInt();
                System.out.println("Here is your book allocation minimum number");
                System.out.println(bookAllocation(arr, s, m));
                break;
            }
            case 2: {
                System.out.println("Please enter the number of cows");
                int b = sc.nextInt();
                System.out.println("Here is maximum distance of cows");
                System.out.println(aggressiveCow(arr, s, b));
                break;
            }
            default:
                System.out.println("Invalid choice");
        }
    }
}