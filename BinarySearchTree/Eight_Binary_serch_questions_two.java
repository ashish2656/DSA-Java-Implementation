
import java.util.Scanner;
class logic3{
    public static int pivot(int a[],int si)
    {
        int s=0;
        int e=si-1;
        int mid=(s+e)/2;
        while(s<e)
        {
            if(a[mid]>=a[0])
            {
                s=mid + 1;
            }
           else {
               e=mid;
            }
            mid=(s+e)/2;
        }
        return s;
    }
    public static int Binry_search(int a[],int s,int e,int k)
    {

        int mid = (s+e)/2;
        while(s<e)
        {
            if(a[mid]==k)
            {
                return mid;
            }
            else if(k>a[mid])
            {
                s=mid+1;
            }
            else
            {
                e=mid-1;
            }
            mid = (s+e)/2;
        }
        return 0;
    }

    public static int serch_sortedarray(int a[],int size,int key)
    {
        int pivot=pivot(a,size);
        if(key>=a[pivot] && key<=a[size-1])
        {
            return  Binry_search(a,pivot,size-1,key);
        }
        else {
            return Binry_search(a,0,pivot-1,key);
        }
    }
 public static int squre_root(int key)
 {
     int s=0;
     int ans=0;
     int e=key -1 ;
     int mid = (s+e)/2;
     while(s<=e)
     {
         if(key==mid*mid)
         {
             return mid;
         }
         else if(mid*mid<key)
         {
             ans=mid;
             s=mid+1;
         }
         else
         {
             e=mid -1;
         }
         mid=(s+e)/2;
     }
     return ans;
 }


}




public class Eight_Binary_serch_questions_two extends logic3 {
public static void main(String[] args)
{
    System.out.println("Pleas enter the size and elements of the array");
    Scanner sc=new Scanner(System.in);
    int s=sc.nextInt();
    int arr[]=new int[646];
    for (int i=0;i<s;i++)
    {
        arr[i]=sc.nextInt();
    }
   System.out.println("Pleas select the option");
    System.out.println("1.pivot element in arry");
    System.out.println("2.serch in sorted and roteted array");
    System.out.println("3.squre root of integer");
    int c=sc.nextInt();
    switch (c)
    {
        case 1:
        {
         System.out.println("here is your pivot element");
            System.out.println(pivot(arr,s));
            break;
        }
        case 2:
        {
            System.out.println("pleas enter the key that you wanted in array");
            int i = sc.nextInt();
            System.out.println("here is your index");
            System.out.println(serch_sortedarray(arr,s,i));
        }
        case 3:{
            System.out.println("pleas enter the integer");
            int in = sc.nextInt();
            System.out.println("here is your square root");
            System.out.println(squre_root(in));

            }
    }
}


}
