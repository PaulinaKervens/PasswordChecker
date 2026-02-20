package edu.bhcc;

/**
 * Minimum Length Class Checker.
 */
public class MinimumLength implements PasswordRule {

    /**
     * Attribute to store the minimum length gave.
     */
    private int minLength;  // To make the length dynamic

    /**
     * Constructor with param.
     * @param minimumLength is the minimum char a password should have.
     */
    public MinimumLength(final int minimumLength) {
        this.minLength = minimumLength;
    }



    /**
     * Return the Rule Description.
     * @return rule description.
     */
    @Override
    public String getRuleDescription() { return "Password length >= " + minLength; }


    /**
     * Determines if the specified password is valid.
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) {
        // Simple return true if the password string is more than minimumLength char
        return password.length() >= minLength;
    }

}
