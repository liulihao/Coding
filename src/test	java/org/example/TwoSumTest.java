package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TwoSumTest {
    @Test
    public void testTwoSum() {
        TwoSum solution = new TwoSum();
        int[] result = solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        assertArrayEquals(new int[]{0, 1}, result);
    }

    @Test
    public void testTwoSumNoSolution() {
        TwoSum solution = new TwoSum();
        int[] result = solution.twoSum(new int[]{1, 2, 3}, 7);
        assertEquals(0, result.length);
    }

    @Test
    public void testTwoSumNegativeNumbers() {
        TwoSum solution = new TwoSum();
        int[] result = solution.twoSum(new int[]{-1, -2, -3, -4, -5}, -8);
        assertArrayEquals(new int[]{2, 4}, result);
    }
}
