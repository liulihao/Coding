package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FibonacciTest {
    @Test
    public void testFibonacciRecursive() {
        Fibonacci solution = new Fibonacci();
        assertEquals(0, solution.fibonacciRecursive(0));
        assertEquals(1, solution.fibonacciRecursive(1));
        assertEquals(1, solution.fibonacciRecursive(2));
        assertEquals(2, solution.fibonacciRecursive(3));
        assertEquals(55, solution.fibonacciRecursive(10));
    }

    @Test
    public void testFibonacciIterative() {
        Fibonacci solution = new Fibonacci();
        assertEquals(0, solution.fibonacciIterative(0));
        assertEquals(1, solution.fibonacciIterative(1));
        assertEquals(1, solution.fibonacciIterative(2));
        assertEquals(2, solution.fibonacciIterative(3));
        assertEquals(55, solution.fibonacciIterative(10));
    }

    @Test
    public void testFibonacciDP() {
        Fibonacci solution = new Fibonacci();
        assertEquals(0, solution.fibonacciDP(0));
        assertEquals(1, solution.fibonacciDP(1));
        assertEquals(1, solution.fibonacciDP(2));
        assertEquals(2, solution.fibonacciDP(3));
        assertEquals(55, solution.fibonacciDP(10));
    }

    @Test
    public void testAllMethodsConsistent() {
        Fibonacci solution = new Fibonacci();
        for (int i = 0; i <= 15; i++) {
            int recursive = solution.fibonacciRecursive(i);
            int iterative = solution.fibonacciIterative(i);
            int dp = solution.fibonacciDP(i);
            assertEquals(iterative, recursive);
            assertEquals(dp, recursive);
        }
    }
}
