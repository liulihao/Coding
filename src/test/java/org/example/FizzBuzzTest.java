package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzBuzzTest {
    @Test
    public void testFizzBuzz() {
        FizzBuzz solution = new FizzBuzz();
        // Test that it runs without exception
        assertDoesNotThrow(() -> solution.fizzBuzz(15));
    }

    @Test
    public void testFizzBuzzZero() {
        FizzBuzz solution = new FizzBuzz();
        assertDoesNotThrow(() -> solution.fizzBuzz(0));
    }

    @Test
    public void testFizzBuzzNegative() {
        FizzBuzz solution = new FizzBuzz();
        assertDoesNotThrow(() -> solution.fizzBuzz(-5));
    }
}
