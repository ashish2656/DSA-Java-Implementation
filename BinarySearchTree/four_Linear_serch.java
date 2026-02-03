import java.util.Scanner;

 class b {
     public static boolean serch(int size, int a[]) {
         System.out.println("pleas enter the key you want to found in array");
         Scanner m = new Scanner(System.in);
         boolean g;
         int key = m.nextInt();
         for (int i = 0; i < size; i++) {
             if (a[i] == key) {
                 return true;
             }
         }
         return false;
     }
 }




public class four_Linear_serch extends b{
    public static void main(String[] args)
    {
        System.out.println("pleas enter the size of array and the elements of the array");
        Scanner sc = new Scanner(System.in);
        int x= sc.nextInt();
        int[] arr = new int[1000];
        for (int i=0; i<x ; i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("pleas enter 1 for linear serch and 2 for reverse array");
        int o=sc.nextInt();


        switch (o) {
            case 1: {
                boolean g = serch(x, arr);
                if (g == true) {
                    System.out.println("congrats your key is found in array");
                } else {
                    System.out.println("we cannot found your key in arry");
                }
            }
            case 2: {

            }
        }
    }
 }
