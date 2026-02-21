package edu.bhcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class PasswordCheckerTest {
    @Test
    void testPasswordValidation() {
        ArrayList<PasswordRule> rules = new ArrayList<>();      // ArrayList to add rules
        rules.add(new MinimumLength(5));                        // Add Length
        rules.add(new ContainsUpperCase());                     // Add Upper Case
        rules.add(new ContainsSpecialChar("#$%@"));             // Add Special Char
        rules.add(new ContainsLowerCase());                     // Add Lower Case
        rules.add(new ContainsNumber());                        // Add Number

        PasswordChecker checker = new PasswordChecker(rules);   // A New Password Checker Object

        PasswordResults results = checker.validate("kerv12$KP#@");     // A Good Password Based On The Rules
        assertEquals(5, results.getRulesPassed().size());
        assertEquals(0, results.getRulesFailed().size());

        results = checker.validate("kpash484");               // Meets length, No uppercase
        assertEquals(3, results.getRulesPassed().size());       // The getRulesPassed ArrayList must has 3 rules passed
        assertEquals(2, results.getRulesFailed().size());   // The getRulesPassed ArrayList must has 2 rules Failed
    }

}