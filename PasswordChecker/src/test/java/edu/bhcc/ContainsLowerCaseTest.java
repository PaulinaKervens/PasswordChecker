package edu.bhcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class ContainsLowerCaseTest {
    @Test
    void testContainsLowerCaseValidation() {
        ContainsLowerCase rule = new ContainsLowerCase();
        assertTrue(rule.isValid("kerv#$&"));    // AssertTrue take only one arg
        assertFalse(rule.isValid("KERVENS"));       // AssertFalse take only one arg
    }
}
