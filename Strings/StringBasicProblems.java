import java.util.Scanner;
import java.util.Vector;

public class StringBasicProblems {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please select the option");
        int ch = sc.nextInt();
        System.out.println("1. is for Palindrome string");
        switch (ch) {
            case 1: {
                System.out.println("Please enter the size of your string and elements");
                int x = sc.nextInt();
                Vector<Character> vec = new Vector<>();
                for (int i = 0; i < x; i++) {
                    vec.add(sc.next().charAt(0));
                }
                StringBuilder sb = new StringBuilder();
                for (Character c : vec) {
                    sb.append(c);
                }
                String inputString = sb.toString();
                System.out.println("Your string is " + isPalindrome(inputString) + " for palindrome.");
                break;
            }
            case 2:
            {
                System.out.println("pleas enter the string");
                String sg=sc.next();
                char a=GetMaximumOccu(sg);
                System.out.println(a);
            break;
            }
            case 3:
            {
                System.out.println("Pleas enter the String and part");
                String s= sc.next();
                String part= sc.next();
                System.out.println("here is your String "+RemoveOccurence(s,part));
            }

            default:
                System.out.println("Invalid option.");
        }
    }

    public static boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < s.length(); j++) {
            if (valid(s.charAt(j))) {
                sb.append(isLowerCase(s.charAt(j)));
            }
        }
        return checkPalindromeString(sb.toString());
    }

    public static char isLowerCase(char ch) {
        if ((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
            return ch;
        }
        return (char) (ch - 'A' + 'a');
    }

    public static boolean valid(char ch) {
        return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9');
    }

    public static boolean checkPalindromeString(String a) {
        int s = 0;
        int e = a.length() - 1;
        while (s < e) {
            if (a.charAt(s) != a.charAt(e)) {
                return false;
            }
            s++;
            e--;
        }
        return true;
    }

    public static char GetMaximumOccu(String s) {
        int[] arr = new int[26]; // Array to store frequencies of 'a' to 'z'

        // Count frequencies of each character in the string
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                int number = ch - 'a'; // Calculate index for character 'a' to 'z'
                arr[number]++;
            }
        }

        int maxi = 0; // Variable to store maximum frequency
        int ans = -1; // Variable to store the index of character with maximum frequency

        // Find character with maximum frequency
        for (int i = 0; i < 26; i++) {
            if (arr[i] > maxi) {
                maxi = arr[i];
                ans = i;
            }
        }

        // Convert index back to character and return
        if (ans == -1) {
            return '\0'; // Return null character if no valid character found
        } else {
            char finalans = (char) ('a' + ans);
            return finalans;
        }
    }
    public static String RemoveOccurence(String s, String part) {
        // Check if the substring part is present in the string s
        while (s.contains(part)) {
            // Replace all occurrences of part with an empty string ""
            s = s.replace(part, "");
        }
        return s;
    }

}
