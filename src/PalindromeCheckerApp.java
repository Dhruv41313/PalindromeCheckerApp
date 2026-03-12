// File: UseCase12PalindromeCheckerApp.java

import java.util.*;

// Strategy interface
interface PalindromeStrategy {
    boolean checkPalindrome(String input);
}

// Concrete strategy using Stack
class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean checkPalindrome(String input) {
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        Stack<Character> stack = new Stack<>();

        for (char c : cleaned.toCharArray()) {
            stack.push(c);
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return cleaned.equals(reversed.toString());
    }
}

// Concrete strategy using Deque
class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean checkPalindrome(String input) {
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        Deque<Character> deque = new ArrayDeque<>();

        for (char c : cleaned.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }
}

// Context class that uses a strategy
class PalindromeChecker {
    private PalindromeStrategy strategy;

    // Inject strategy at runtime
    public PalindromeChecker(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean check(String input) {
        return strategy.checkPalindrome(input);
    }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string to check palindrome: ");
        String input = sc.nextLine();

        System.out.println("Choose strategy: 1. Stack  2. Deque");
        int choice = sc.nextInt();

        PalindromeChecker checker;

        if (choice == 1) {
            checker = new PalindromeChecker(new StackStrategy());
        } else {
            checker = new PalindromeChecker(new DequeStrategy());
        }

        boolean result = checker.check(input);

        if (result) {
            System.out.println("\"" + input + "\" is a palindrome (Strategy Pattern).");
        } else {
            System.out.println("\"" + input + "\" is NOT a palindrome (Strategy Pattern).");
        }

        sc.close();
    }
}
