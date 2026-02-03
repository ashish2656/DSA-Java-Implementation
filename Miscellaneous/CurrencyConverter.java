import java.util.*;

class CurrencyConverter {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide an integer as a command-line argument.");
            return;
        }

        int a = Integer.parseInt(args[0]);
        int c = a * 100;
        System.out.println("Currency in rupees=" + c);

        Scanner S1 = new Scanner(System.in);
        System.out.println("Enter a value: ");
        int R = S1.nextInt();
        int P = R * 100;
        System.out.println("Currency in Rupees=" + P);

        System.out.print("\nName : ASHISH DODIYA \nID : 23DCS024 ");
    }
}
