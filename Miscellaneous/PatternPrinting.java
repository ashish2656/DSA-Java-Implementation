import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

class PatternPrinting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("pleas enter the number of the row");
        int n = sc.nextInt();


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 1; j <= n; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
        int c=1;
        System.out.println();
        for(int i=0;i<n;i++)
        {
            for (int j=0;j<n;j++)
            {
                System.out.print(c);
                c++;
            }
            System.out.println();
        }
        for (int i=0; i<n; i++ )
        {
            for (int j=0; j <=i ; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
        for(int i=1; i<=n ; i++)
        {
            int a=i;
            for(int j=1;j<=i;j++)
            {
                System.out.print(a);
                a++;
            }
            System.out.println();
        }
        System.out.println();
        for (int i=1;i<=n;i++) {
            int s = i;
            for (int j = 1; j <= i; j++) {
                System.out.print(s);
                 s--;
            }
            System.out.println();
        }
        System.out.println();

        for (int i=1; i<=n;i++)
        {
            for(int j=1;j<=i;j++)
            {
                char x =(char)('A'+i-1);
                System.out.print(x);
            }
            System.out.println();
        }
        System.out.println();

        for(int i=0; i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                char v=(char)('A'+n-j-1);
                System.out.print(v);
            }
            System.out.println();
        }
        System.out.println();

        for(int i=1;i<=n;i++)
        {
            for(int j=n-i;j>0;j--) {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            
            System.out.println();
        }

    }
}
