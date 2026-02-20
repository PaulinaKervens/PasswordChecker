package edu.bhcc;

/**
 * Contains Number Checker Class.
 */
public class ContainsNumber implements PasswordRule {

    /**
     * Return the Rule Description.
     * @return rule description.
     */
    public String getRuleDescription(){
        return "Password contains at least one number.";
    }


    /**
     * Determines if the specified password is valid.
     * @return true or false.
     */
    public boolean isValid(String password) {
        // Foreach loop over each character
        for(char c : password.toCharArray())
            // Check if the character is a number
            if (Character.isDigit(c))
                return true;     // if one of them is a number
        return false;   // if any of them is a number
    }


}
