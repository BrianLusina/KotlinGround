package com.javaground.algorithms.arrays.runningsum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class RunningSumTest {
    public static Stream<Arguments> testCases() {
        return Stream.of(
                Arguments.of(
                        new int[]{1, 2, 3, 4},
                        new int[]{1, 3, 6, 10}
                ),
                Arguments.of(
                        new int[]{1, 1, 1, 1, 1},
                        new int[]{1, 2, 3, 4, 5}
                ),
                Arguments.of(
                        new int[]{3, 1, 2, 10, 1},
                        new int[]{3, 4, 6, 16, 17}
                )
        );
    }

    @ParameterizedTest(name = "{index} => runningSum({0}) should return {1}")
    @MethodSource("testCases")
    @DisplayName("Running Sum")
    void runningSum(int[] nums, int[] expected) {
        int[] actual = RunningSum.runningSum(nums);
        assertArrayEquals(expected, actual);
    }
}