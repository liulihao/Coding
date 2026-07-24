package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReverseStringTest {
    @Test
    public void testReverse() {
        ReverseString solution = new ReverseString();
        assertEquals("olleH", solution.reverse("Hello"));
        assertEquals("!dlroW ,olleH", solution.reverse("Hello, World!"));
    }

    @Test
    public void testReverseManual() {
        ReverseString solution = new ReverseString();
        assertEquals("olleH", solution.reverseManual("Hello"));
        assertEquals("!dlroW ,olleH", solution.reverseManual("Hello, World!"));
    }

    @Test
    public void testReverseEmpty() {
        ReverseString solution = new ReverseString();
        assertEquals("", solution.reverse(""));
        assertEquals("", solution.reverseManual(""));
    }

    @Test
    public void testReverseSingleChar() {
        ReverseString solution = new ReverseString();
        assertEquals("a", solution.reverse("a"));
        assertEquals("a", solution.reverseManual("a"));
    }
}
