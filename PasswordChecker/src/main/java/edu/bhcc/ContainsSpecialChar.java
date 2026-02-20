package edu.bhcc;

/**
 * Contains Special Char Class Checker.
 */
public class ContainsSpecialChar implements PasswordRule {

    /**
     * Attributes to contain the special char.
     */
    private String specialChar;


    /**
     * Constructor with param.
     */
    public ContainsSpecialChar(String specialChar) {
        this.specialChar = specialChar;    // Assign the param to the attribute 
    }


    /**
     * Return the Rule Description.
     * @return rule description.
     */
    @Override
    public String getRuleDescription() {
        return "Password contains at least one special character [" + specialChar + "].";
    }


    /**
     * Determines if the specified password is valid.
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) {
        for (char c : password.toCharArray())
            // Condition to check if c is in specialChar
            if (specialChar.indexOf(c) >= 0)
                return true;    // if a special char has been found
        return false;   // If any char are special char
    }


}
