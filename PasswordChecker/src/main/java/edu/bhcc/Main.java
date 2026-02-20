package edu.bhcc;

import java.util.Scanner;
import java.util.ArrayList;


/**
 * Password Checker.
 */
public class Main {
    /**
     * Command Line Password Checker.
     * @param args command line arguments.
     */
    public static void main(String[] args) {
        PasswordChecker checker = getPasswordChecker();
        introduction(); // Call the introduction method
        Scanner scanner = new Scanner(System.in);   // Create a Scanner object
        String password = scanner.next();   // Read from the user
        while(!password.equals("q")) {
            PasswordResults results = checker.validate(password);
            outputResults(results);
            System.out.print("\nEnter password to check, q to quit:  ");
            password = scanner.next();  // Read from the user again
        }
    }

    /**
     * Output Password Results.
     * @param results password results.
     */
    private static void outputResults(PasswordResults results) {
        // ArrayList that contains all rules the password has passed
        ArrayList<String> rulesPassed = results.getRulesPassed();
        // ArrayList that contains all rules the password hasn't passed
        ArrayList<String> rulesFailed = results.getRulesFailed();
        System.out.println(" ");
        for (String ruleDescription: rulesPassed) {
            System.out.println("✅ " + ruleDescription);
        }
        for (String ruleDescription: rulesFailed) {
            System.out.println("⛔ " + ruleDescription);
        }
    }

    /**
     * Output Command Line Introduction.
     */
    final public static void introduction() {
        System.out.println("Password Checker v 1.0");
        System.out.println("-------------------------");
        System.out.print("Enter password to check, q to quit:  ");
    }

    /**
     * Initialize the Password Checker.
     * @return Password Checker.
     */
    private static PasswordChecker getPasswordChecker() {
        // Create an arraylist with passwordRule object
        ArrayList<PasswordRule> ruleList = new ArrayList<>();    // Arraylist of PasswordRule object
        ruleList.add(new MinimumLength(5));                      // New object of MinimumLength with 5 character minimum as argument
        ruleList.add(new ContainsLowerCase());                   // New object of ContainsLowerCase class
        ruleList.add(new ContainsUpperCase());                   // New object of ContainsUpperCase class
        ruleList.add(new ContainsNumber());                      // New object of ContainsNumber class
        ruleList.add(new ContainsSpecialChar("#$%"));            // New object of ContainsSpecialChar class with what special character as argument.
        return new PasswordChecker(ruleList);                   // New object of PasswordChecker class with the arraylist as argument.
    }


}
