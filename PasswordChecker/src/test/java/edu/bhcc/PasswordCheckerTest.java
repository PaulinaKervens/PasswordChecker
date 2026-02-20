package edu.bhcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class PasswordCheckerTest {

    @Test
    void testPasswordValidation() {
        ArrayList<PasswordRule> rules = new ArrayList<>();
        rules.add(new MinimumLength(5));
        rules.add(new ContainsUpperCase());
        PasswordChecker checker = new PasswordChecker(rules);

        PasswordResults results = checker.validate("kerv12$KP"); // too short
        assertEquals(0, results.getRulesPassed().size());
        assertEquals(2, results.getRulesFailed().size());

        results = checker.validate("Kp$484"); // meets length, has uppercase
        assertEquals(2, results.getRulesPassed().size());
        assertEquals(0, results.getRulesFailed().size());
    }
}