import java.util.Scanner;
import java.lang.Math;


class a  {
    public static int rev_intger(int m) {
        int a = 0, c;
        while (m != 0) {
            c = m % 10;
            a = (a * 10) + c;
            m = m / 10;
        }
        return a;
    }
    public static  int  ones_complement(int m)
    {
        int n = m;
        int mask=0;
        while(m!=0)
        {
            mask=(mask << 1) | 1;
            m=m >>1;
        }
        int ans = (~n) & mask;
        return ans;
    }
    public static boolean pom(int m)
    {
        for (int i=0 ; i <= 30; i++)
        {
            double ans = Math.pow(2,i);
            if (ans==m)
            {
                return true;
            }
        }
        return false;
    }
}
class IntegerOperations extends a {

    public static void main(String[] args) {

        System.out.println("pleas enter the desired interger");
        System.out.println("1 for reverse integer 2 for complement 3 for power of two");
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();

        switch (b) {
            case 1: {
                System.out.println("pleas enter the desired integer");
                b = sc.nextInt();
                System.out.println("here is your revered integer");//
                System.out.println(rev_intger(b));
                break;
            }
            case 2: {
                System.out.println("pleas enter the desired integer for complement");
                b = sc.nextInt();
                System.out.println("here is your cpompleamented integer");
                System.out.println(ones_complement(b));
                break;
            }
            case 3: {
                System.out.println("pleas enter the desired integer for cpower");
                b = sc.nextInt();
                System.out.println("here is your clarification of power integer");
                System.out.println(pom(b));
                break;
            }
        }
    }
}



