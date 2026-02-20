package edu.bhcc;

import java.util.ArrayList;

/**
 * Password Checker Class.
 */
public class PasswordChecker {

    /**
     * Arraylist attributes rulesList.
     */
    private ArrayList<PasswordRule> rulesList;  // ArrayList to save list of rules

    /**
     * Constructor with argument.
     * @param rulesList ArrayList of PasswordRule object.
     */
    public PasswordChecker(ArrayList<PasswordRule> rulesList){
        this.rulesList = rulesList;     // Assign the parameter value to the arrayList of PasswordRule attribute.
    }


    /**
     * This method check the validation of a password by checking over all rules and add it to a specific arraylist
     * depend on it passed or not.
     * @param password The password getting from the user.
     * @return A new object of PasswordResults() with two param, from the PasswordResults constructor.
     * that is two arrayList of String object.
     */
    public PasswordResults validate(String password) {
        ArrayList<String> rulesPassed = new ArrayList<>();      // An arraylist that will contain any rule that passed
        ArrayList<String> rulesFailed = new ArrayList<>();      // An arraylist that will contain any rule that failed
        for (PasswordRule rule : rulesList) {                   // Read the attribute ruleList value by value.
            if (rule.isValid(password)) {       // condition to check over the rule
                rulesPassed.add(rule.getRuleDescription());     // if rule passed, add it to the arraylist passed
            } else {
                rulesFailed.add(rule.getRuleDescription());     // if rule failed, add it to the arraylist failed
            }
        }
        return new PasswordResults(rulesPassed, rulesFailed);   // A new password results object with two Arraylist of string object
    }

}