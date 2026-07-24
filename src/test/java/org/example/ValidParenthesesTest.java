package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidParenthesesTest {
    @Test
    public void testIsValid() {
        ValidParentheses solution = new ValidParentheses();
        assertTrue(solution.isValid("()"));
        assertTrue(solution.isValid("()[]{}"));
        assertTrue(solution.isValid("{[]}"));
        assertFalse(solution.isValid("(]"));
        assertFalse(solution.isValid("([)]"));
    }

    @Test
    public void testIsValidEmpty() {
        ValidParentheses solution = new ValidParentheses();
        assertTrue(solution.isValid(""));
    }

    @Test
    public void testIsValidSingleBracket() {
        ValidParentheses solution = new ValidParentheses();
        assertFalse(solution.isValid("("));
        assertFalse(solution.isValid("["));
        assertFalse(solution.isValid("{"));
        assertFalse(solution.isValid(")"));
        assertFalse(solution.isValid("]"));
        assertFalse(solution.isValid("}"));
    }

    @Test
    public void testIsValidNested() {
        ValidParentheses solution = new ValidParentheses();
        assertTrue(solution.isValid("({[]})"));
        assertTrue(solution.isValid("((({{{[[[]]]}}})))"));
        assertFalse(solution.isValid("({[})"));
    }
}
