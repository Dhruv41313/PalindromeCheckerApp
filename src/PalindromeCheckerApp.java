// File: UseCase11PalindromeCheckerApp.java

import java.util.Scanner;

// Encapsulated PalindromeChecker class
class PalindromeChecker {

    // Public method to expose palindrome checking
    public boolean checkPalindrome(String input) {
        // Preprocess: remove non-alphanumeric characters and normalize case
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Delegate to recursive helper
        return isPalindrome(cleaned, 0, cleaned.length() - 1);
    }

    // Private recursive helper method
    private boolean isPalindrome(String str, int start, int end) {
        if (start >= end) {
            return true; // Base condition
        }
        if (str.charAt(start) != str.charAt(end)) {
            return false; // Mismatch
        }
        return isPalindrome(str, start + 1, end - 1); // Recursive call
    }
}

public class UseCase11PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string to check palindrome: ");
        String input = sc.nextLine();

        // Use the PalindromeChecker service class
        PalindromeChecker checker = new PalindromeChecker();
        boolean result = checker.checkPalindrome(input);

        if (result) {
            System.out.println("\"" + input + "\" is a palindrome (OOP encapsulated check).");
        } else {
            System.out.println("\"" + input + "\" is NOT a palindrome (OOP encapsulated check).");
        }

        sc.close();
    }
}
