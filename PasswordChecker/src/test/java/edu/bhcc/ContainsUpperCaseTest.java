package edu.bhcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContainsUpperCaseTest {
    @Test
    void testContainsUpperCaseValid() {
        ContainsUpperCase rule = new ContainsUpperCase();
        assertTrue(rule.isValid("345PaSSwoRd232"));
        assertFalse(rule.isValid("abcdabcd"));
    }
}
