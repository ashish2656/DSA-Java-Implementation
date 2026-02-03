import java.util.Vector;
import java.util.Scanner;

public class PhoneKeypadLetterCombinations {

    public static void solve(String input, StringBuilder combination, int index, Vector<String> mappings, Vector<String> ans) {
        // Base case: When we have formed a complete combination
        if (index == input.length()) {
            ans.add(combination.toString());
            return;
        }

        // Get the current digit from input
        int digit = input.charAt(index) - '0';

        // Get the corresponding characters for the current digit
        String characters = mappings.get(digit);

        // Iterate over each character and recursively form combinations
        for (int i = 0; i < characters.length(); i++) {
            // Append current character to combination
            combination.append(characters.charAt(i));

            // Recursively call solve for the next index
            solve(input, combination, index + 1, mappings, ans);

            // Backtrack: Remove the last character to explore other combinations
            combination.deleteCharAt(combination.length() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter digits:");
        String input = sc.nextLine().trim();

        // If input is empty, handle edge case
        if (input.isEmpty()) {
            System.out.println("No valid combinations.");
            return;
        }

        // Mapping of digits to corresponding characters on phone keypad
        Vector<String> mappings = new Vector<>();
        mappings.add("");    // 0
        mappings.add("");    // 1
        mappings.add("abc"); // 2
        mappings.add("def"); // 3
        mappings.add("ghi"); // 4
        mappings.add("jkl"); // 5
        mappings.add("mno"); // 6
        mappings.add("pqrs");// 7
        mappings.add("tuv"); // 8
        mappings.add("wxyz");// 9

        Vector<String> ans = new Vector<>();
        StringBuilder combination = new StringBuilder();

        // Start recursive function to generate combinations
        solve(input, combination, 0, mappings, ans);

        // Output all generated combinations
        System.out.println("Combinations:");
        for (String str : ans) {
            System.out.println(str);
        }
    }
}
