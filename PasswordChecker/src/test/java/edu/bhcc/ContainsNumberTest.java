package edu.bhcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ContainsNumberTest {
    @Test
    void testValidNumber() {
        ContainsNumber rule = new ContainsNumber();
        assertTrue(rule.isValid("345Password232"));         // True
        assertFalse(rule.isValid("abcdabcd"));              // False
    }
}
