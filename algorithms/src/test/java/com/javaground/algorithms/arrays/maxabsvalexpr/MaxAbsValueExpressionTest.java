package com.javaground.algorithms.arrays.maxabsvalexpr;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MaxAbsValueExpressionTest {
    public static Stream<Arguments> testCases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4}, new int[]{-1, 4, 5, 6}, 13),
                Arguments.of(new int[]{1, -2, -5, 0, 10}, new int[]{0, -2, -1, -7, -4}, 20),
                Arguments.of(new int[]{1, 4, -2, 3}, new int[]{2, -1, 3, -4}, 13),
                Arguments.of(new int[]{1000000, -1000000}, new int[]{-1000000, 1000000}, 4000001),
                Arguments.of(new int[]{7, 7, 7, 7, 7, 7}, new int[]{0, 0, 0, 0, 0, 0}, 5),
                Arguments.of(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8}, new int[]{8, 7, 6, 5, 4, 3, 2, 1, 0}, 24),
                Arguments.of(new int[]{1, 1, 1, 1, -1, -1, -1, -1}, new int[]{1, -1, 1, -1, 1, -1, 1, -1}, 11)
        );
    }

    @ParameterizedTest
    @MethodSource("testCases")
    @DisplayName("Maximum Absolute Value Expression")
    void maxAbsoluteValueExpression(int[] arr1, int[] arr2, int expected) {
        int actual = MaxAbsValueExpression.of(arr1, arr2);
        assertEquals(expected, actual);
    }
}
