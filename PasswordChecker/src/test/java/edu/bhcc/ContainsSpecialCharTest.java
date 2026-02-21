package edu.bhcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContainsSpecialCharTest {
    @Test
    void testContainsSpecialCharValid() {
        ContainsSpecialChar rule = new ContainsSpecialChar("$#@");
        assertTrue(rule.isValid("kerv#$&"));    // True
        assertFalse(rule.isValid("kerv"));      // False
    }
}

