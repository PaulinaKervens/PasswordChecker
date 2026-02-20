package edu.bhcc;

/**
 * Password Rule Interface.
 */
public interface PasswordRule {

    /**
     * Return the Rule Description.
     * @return rule description.
     */
    String getRuleDescription();


    /**
     * Determines if the specified password is valid.
     * @param password the password to validate
     * @return true if valid, false otherwise
     */
    boolean isValid(String password);
}

