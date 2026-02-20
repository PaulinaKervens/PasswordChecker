package edu.bhcc;

import java.util.ArrayList;

/**
 * PasswordResults Class.
 */
public class PasswordResults {

    /**
     * Arraylist attributes.
     */
    private ArrayList<String> rulesPassed;      // ArrayList to save al rules that passed
    private ArrayList<String> rulesFailed;      // ArrayList to save al rules that failed

    /**
     * Constructor with argument.
     * @param rulesPassed Is a list of string object of all rules that passed.
     * @param rulesFailed Is a list of string object of all rules that failed.
     */
    public PasswordResults(ArrayList<String> rulesPassed, ArrayList<String> rulesFailed) {
        this.rulesPassed = rulesPassed;     // Add the rules passed to the attribute rulesPassed
        this.rulesFailed = rulesFailed;     // Add the rules failed to the attribute rulesFailed
    }

    /**
     * Accessor method of rulesFailed attribute.
     * @return The arraylist of all rules that passed
     */
    public ArrayList<String> getRulesPassed() { return rulesPassed; }

    /**
     * Accessor method of rulesFailed attribute.
     * @return The arraylist of all rules failed
     */
    public ArrayList<String> getRulesFailed() { return rulesFailed; }
}