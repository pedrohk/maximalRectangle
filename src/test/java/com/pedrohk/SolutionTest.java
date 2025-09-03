package com.pedrohk;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private Solution solution;

    @BeforeEach
    void setUp() {
        solution = new Solution();
    }

    @Test
    void testExample1() {
        char[][] matrix = {
                {'1', '0', '1', '0', '0'},
                {'1', '0', '1', '1', '1'},
                {'1', '1', '1', '1', '1'},
                {'1', '0', '0', '1', '0'}
        };
        assertEquals(6, solution.maximalRectangle(matrix));
    }

    @Test
    void testSingleElementZero() {
        char[][] matrix = {{'0'}};
        assertEquals(0, solution.maximalRectangle(matrix));
    }

    @Test
    void testSingleElementOne() {
        char[][] matrix = {{'1'}};
        assertEquals(1, solution.maximalRectangle(matrix));
    }

    @Test
    void testEmptyMatrix() {
        char[][] matrix = {};
        assertEquals(0, solution.maximalRectangle(matrix));
    }

    @Test
    void testEmptyRowMatrix() {
        char[][] matrix = {{}};
        assertEquals(0, solution.maximalRectangle(matrix));
    }

    @Test
    void testAllOnes() {
        char[][] matrix = {
                {'1', '1', '1'},
                {'1', '1', '1'},
                {'1', '1', '1'}
        };
        assertEquals(9, solution.maximalRectangle(matrix));
    }

    @Test
    void testAllZeros() {
        char[][] matrix = {
                {'0', '0', '0'},
                {'0', '0', '0'}
        };
        assertEquals(0, solution.maximalRectangle(matrix));
    }

    @Test
    void testSingleRow() {
        char[][] matrix = {
                {'1', '1', '0', '1', '1', '1'}
        };
        assertEquals(3, solution.maximalRectangle(matrix));
    }

    @Test
    void testSingleColumn() {
        char[][] matrix = {
                {'1'},
                {'1'},
                {'0'},
                {'1'}
        };
        assertEquals(2, solution.maximalRectangle(matrix));
    }

    @Test
    void testComplexCase() {
        char[][] matrix = {
                {'0', '1', '1', '0', '1'},
                {'1', '1', '0', '1', '0'},
                {'0', '1', '1', '1', '0'},
                {'1', '1', '1', '1', '0'},
                {'1', '1', '1', '1', '1'},
                {'0', '0', '0', '0', '0'}
        };
        assertEquals(9, solution.maximalRectangle(matrix));
    }
}
