package edu.bhcc;

/**
 * Contains Upper Case Class Checker.
 */
public class ContainsUpperCase implements PasswordRule {

    /**
     * Return the Rule Description.
     * @return rule description.
     */
    @Override
    public String getRuleDescription() {
        return "Password contains at least one lower case character.";
    }


    /**
     * Determines if the specified password is valid.
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) {
        // Read the password via foreach loop
        for (char c : password.toCharArray())
            if (Character.isUpperCase(c))
                return true; // passed the rule
        return false;   // Failed the rule, no Uppercase letter found
    }


}
