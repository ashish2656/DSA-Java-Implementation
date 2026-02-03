import java.util.Scanner;

class logic1{
    public static int Binry_search(int a[],int size,int k)
    {
        int s=0;
        int e=size-1;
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

}





public class six_binary_serch extends logic1{
public static void main(String[] args)
{
    System.out.println("Pleas enter the array size and elements");
    Scanner sc= new Scanner(System.in);
    int a=sc.nextInt();
    int arr[]=new int[444444];
    for(int i=0;i<a;i++)
    {
        arr[i]=sc.nextInt();
    }
    System.out.println("pleas enter the key you want ");
    int key=sc.nextInt();
    System.out.println("here is your key in array");
    System.out.println(Binry_search(arr,a,key));

}



}
