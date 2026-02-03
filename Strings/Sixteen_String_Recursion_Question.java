import java.util.Scanner;
import java.util.Vector;
class logic19
{
      public static boolean Checkplindrome(String d,int a ,int b)
      {
          if(a>b)
          {
              return true;
          }
          if(d.charAt(a) != d.charAt(b) )
          {
              return false;
          }
          return Checkplindrome(d,a+1,b-1);
      }

      public static int power(int a,int b)
      {
          if(b==0)
          {
              return 1;
          }
          if(b==1)
          {
              return a;
          }
          int ans=power(a,b/2);
          if(b%2==0)
          {
              return ans*ans;
          }
          else
          {
              return a*ans*ans;
          }
      }






}

public class Sixteen_String_Recursion_Question extends logic19{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);



    System.out.println("pleas enter the Choice");
    int ch=sc.nextInt();
    switch (ch)
    {
        case 1:
        {System.out.println("pleas enter the String");
            String s =sc.next();
          System.out.println("your string is plaindrome for " + Checkplindrome(s,0,s.length()-1));
        }
        case 2:
        {
            System.out.println("Enter the element andd its power");
            int x,y;
            x=sc.nextInt();y=sc.nextInt();
            System.out.println("here is your power " + power(x,y));


        }
    }
}
}
