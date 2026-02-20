package edu.bhcc;


/**
 * Contains Lower Case Checker.
 */
public class ContainsLowerCase implements PasswordRule {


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
            if (Character.isLowerCase(c))
                return true; // passed the rule
        return false;   // Failed the rule, no lowercase letter found
    }


}
