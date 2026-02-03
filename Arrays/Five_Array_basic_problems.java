import java.util.Scanner;
import java.util.*;

 class logic {

     public static void swapAlternate(int a[], int size) {
         int temp[] = new int[1000];
         for (int i = 0; i < size; i++) {
             if (i + 1 < size) {
                 temp[i] = a[i];
                 a[i] = a[i + 1];
                 a[i + 1] = temp[i];
             }
         }

     }

     public static int find_unique_element(int a[], int size) {
         int ans = 0;
         for (int i = 0; i < size; i++) {
             ans = ans ^ a[i];
         }
         return ans;
     }

     public static int find_duplicates(int a[], int size) {
         int ans = 0;
         for (int i = 0; i < size; i++) {
             ans = ans ^ a[i];
         }
         for (int i = 0; i < size; i++) {
             ans = ans ^ i;
         }
         return ans;


     }


     public class Five_Array_basic_problems extends logic {
         public static void main(String[] args) {
             System.out.println("Pleas enter the array size and element");
             Scanner sc = new Scanner(System.in);
             int a = sc.nextInt();
             int arr[] = new int[1000];
             for (int i = 0; i < a; i++) {
                 arr[i] = sc.nextInt();
             }
             System.out.println("pleas select the option of your coice 1 is for swap alternate and 2 is for find unique element ");
             System.out.println("select 3 for  find 2m + 3 array duplicates");
             int b = sc.nextInt();
             switch (b) {
                 case 1: {
                     swapAlternate(arr, a);
                     for (int i = 0; i < a; i++) {
                         System.out.println(arr[i]);
                     }
                 }
                 case 2: {
                     System.out.println("your unique element is ");
                     System.out.println(find_unique_element(arr, a));
                 }
                 case 3: {
                     System.out.println("here is your duplicate array");
                     System.out.println(find_duplicates(arr, a));
                 }
                 case 4:
                 {

                 }
             }
         }
     }
 }
