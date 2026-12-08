package com.javaground.algorithms.trees.cyclelengthqueries;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class CycleLengthQueriesTest {
    public static Stream<Arguments> testCases() {
        return Stream.of(
                Arguments.of(3, new int[][]{{5, 3}, {4,7}, {2,3}}, new int[]{4,5,3}),
                Arguments.of(2, new int[][]{{1, 2}}, new int[]{2}),
                Arguments.of(4, new int[][]{{4, 7}, {8,11}}, new int[]{5, 5}),
                Arguments.of(2, new int[][]{{2, 3}}, new int[]{3}),
                Arguments.of(5, new int[][]{{1, 16},{2,17}}, new int[]{5,4}),
                Arguments.of(10, new int[][]{{512, 1023},{512,513}}, new int[]{19,3}),
                Arguments.of(25, new int[][]{{1, 16777216},{16777216,33554431}, {16777216, 16777217}}, new int[]{25,49, 3})
        );
    }

    @ParameterizedTest
    @MethodSource("testCases")
    void cycleLengthQueries(int n, int[][] queries, int[] expected) {
        int[] actual = CycleLengthQueries.of(n, queries);
        assertArrayEquals(expected, actual);
    }
}