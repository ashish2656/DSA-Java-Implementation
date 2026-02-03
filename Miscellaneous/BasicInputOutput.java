import java.util.Scanner;
class BasicInputOutput{

public static void main(String[] args)
{
    Scanner input = new Scanner(System.in);
    System.out.println("enter the first  number you want");
    int a = input.nextInt();
    System.out.println("enter the second  number you want");
    int b = input.nextInt();
    System.out.println(a+b);

}


}
