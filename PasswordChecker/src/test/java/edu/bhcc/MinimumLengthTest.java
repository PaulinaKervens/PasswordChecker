package edu.bhcc;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class MinimumLengthTest {
    @Test
    void testValidLength() {
        MinimumLength rule = new MinimumLength(5);
        assertEquals(true, rule.isValid("Password1"));
        assertEquals(false, rule.isValid("abcd"));
    }
}

