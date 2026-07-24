package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PalindromeTest {
    @Test
    public void testIsPalindrome() {
        Palindrome solution = new Palindrome();
        assertTrue(solution.isPalindrome("racecar"));
        assertTrue(solution.isPalindrome("madam"));
        assertFalse(solution.isPalindrome("hello"));
        assertFalse(solution.isPalindrome("world"));
    }

    @Test
    public void testIsPalindromeEmpty() {
        Palindrome solution = new Palindrome();
        assertTrue(solution.isPalindrome(""));
        assertTrue(solution.isPalindrome("a"));
    }

    @Test
    public void testIsPalindromeNumber() {
        Palindrome solution = new Palindrome();
        assertTrue(solution.isPalindromeNumber(121));
        assertTrue(solution.isPalindromeNumber(12321));
        assertFalse(solution.isPalindromeNumber(123));
        assertFalse(solution.isPalindromeNumber(-121));
    }

    @Test
    public void testIsPalindromeNumberZero() {
        Palindrome solution = new Palindrome();
        assertTrue(solution.isPalindromeNumber(0));
        assertFalse(solution.isPalindromeNumber(10));
    }
}
