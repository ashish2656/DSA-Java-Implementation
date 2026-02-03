import java.util.Scanner;

class logic2{
    public static int  leftfirsocc(int a[],int size,int key)
    {
     int s,e,mid,ans=0;
     s=0;
     e=size-1;
     mid=(s+e)/2;
     while(s<=e)
     {
         if(a[mid]==key)
         {
             ans=mid;
             e=mid-1;
         }
         else if(a[mid]<key)
         {
             s=mid+1;
         }
         else if(a[mid]>key)
         {
             e=mid-1;
         }
         mid = s+ (e-s)/2;
     }
     return ans;
    }

    public static int  rigthfirsocc(int a[],int size,int key)
    {
        int s,e,mid,ans=0;
        s=0;
        e=size-1;
        mid=(s+e)/2;
        while(s<=e)
        {
            if(a[mid]==key)
            {
                ans=mid;
                s=mid+1;
            }
            else if(a[mid]<key)
            {
                s=mid+1;
            }
            else if(a[mid]>key)
            {
                e=mid-1;
            }
            mid = s+ (e-s)/2;
        }
        return ans;
    }
    public static int Peakarrayindex(int a[],int size)
    {

        int s=0;
        int e=size-1;
        int mid=(s+e)/2;



        while(s<e)
        {
            if(a[mid]<a[mid+1])
            {
                s=mid+1;
            }
            else
            {
                e=mid;
            }
            mid=(s+e)/2;
        }
        return s;
    }


}


public class seven_Binary_serch_questions extends logic2 {
public static void main(String[] args)
{
    System.out.println("pleas enter the array size and value");
    Scanner sc = new Scanner(System.in);
    int s= sc.nextInt();
    int arr[]=new int[1100000];
    for (int i= 0;i<s;i++)
    {
        arr[i]=sc.nextInt();
    }
    System.out.println("ples select the option you want go your code");
    System.out.println("1.firzt and last occrence 2.peak in mountain array");
    int choice=sc.nextInt();
    switch (choice) {
        case 1:
            ;
        {

            System.out.println("Pleas enter the key you want for first occrenc and last occurence");
            int k = sc.nextInt();
            System.out.println("the left most first occurence is ");
            System.out.println(leftfirsocc(arr, s, k));
            System.out.println("the right most first occurence is ");
            System.out.println(rigthfirsocc(arr, s, k));

        } case 2:
        {
            System.out.println("plsas here is you peak element");
            System.out.println(Peakarrayindex(arr,s));
         }

                     }
   }
  }



