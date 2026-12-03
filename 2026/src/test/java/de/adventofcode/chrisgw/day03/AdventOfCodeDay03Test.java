package de.adventofcode.chrisgw.day03;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static de.adventofcode.chrisgw.TestUtils.readAllLinesOfClassPathResource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


class AdventOfCodeDay03Test {


    @ParameterizedTest
    @MethodSource("firstPartTestCases")
    void solveAocPuzzle_firstPart_example(int expectedResult, List<String> input) {
        int result = new AdventOfCodeDay03(input).solveFirstPart();
        assertEquals(expectedResult, result, "firstPart example");
    }

    @Test
    void solveAocPuzzle_firstPart_myPuzzleInput() {
        List<String> inputLines = readAllLinesOfClassPathResource("/puzzleInputDay03.txt");
        int result = new AdventOfCodeDay03(inputLines).solveFirstPart();
        assertEquals(285, result, "firstPart myPuzzleInput");
    }


    @ParameterizedTest
    @MethodSource("secondPartTestCases")
    void solveAocPuzzle_secondPart_example(int expectedResult, List<String> input) {
        int result = new AdventOfCodeDay03(input).solveSecondPart();
        assertEquals(expectedResult, result, "secondPart example");
    }

    @Test
    void solveAocPuzzle_secondPart_myPuzzleInput() {
        List<String> inputLines = readAllLinesOfClassPathResource("/puzzleInputDay03.txt");
        int result = new AdventOfCodeDay03(inputLines).solveSecondPart();
        assertNotEquals(796, result, "secondPart myPuzzleInput too low");
        assertEquals(912, result, "secondPart myPuzzleInput");
    }


    static Stream<Arguments> firstPartTestCases() {
        return Stream.of(
                // For example, each of these small maps contains one square:
                Arguments.of(1, List.of(
                        "#...#",
                        ".....",
                        ".....",
                        ".....",
                        "#...#")),
                Arguments.of(1, List.of(
                        ".#..#",
                        ".....",
                        ".....",
                        ".#..#",
                        ".....")),
                Arguments.of(1, List.of(
                        ".....",
                        ".....",
                        ".##..",
                        ".##..",
                        ".....")),
                Arguments.of(1, List.of(
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#")),
                // These maps each contain two squares:
                Arguments.of(2, List.of(
                        "#..#",
                        ".##.",
                        ".##.",
                        "#..#")),
                Arguments.of(2, List.of(
                        "#...#",
                        ".....",
                        "..#.#",
                        ".....",
                        "#.#.#")),
                Arguments.of(2, List.of(
                        "#...#..",
                        ".......",
                        "..#...#",
                        ".......",
                        "#...#..",
                        ".......",
                        "..#...#")),
                Arguments.of(2, List.of(
                        ".##..",
                        ".##.#",
                        ".....",
                        "#.##.",
                        "..##.")),
                // This map contains 5 squares (four small and one large):
                Arguments.of(5, List.of(
                        "#.#.#",
                        ".....",
                        "#.#.#",
                        ".....",
                        "#.#.#")),
                // This map contains 30 squares:
                Arguments.of(30, List.of(
                        "#####",
                        "#####",
                        "#####",
                        "#####",
                        "#####"))
        );
    }


    static Stream<Arguments> secondPartTestCases() {
        return Stream.of(
                // For example, these maps each contain one square:
                Arguments.of(1, List.of(
                        "#...#",
                        ".....",
                        ".....",
                        ".....",
                        "#...#")),
                Arguments.of(1, List.of(
                        ".#...",
                        "....#",
                        ".....",
                        "#....",
                        "...#.")),
                Arguments.of(1, List.of(
                        "..#..",
                        ".....",
                        "#...#",
                        ".....",
                        "..#..")),
                Arguments.of(1, List.of(
                        "....#..",
                        ".......",
                        "#......",
                        ".......",
                        "......#",
                        ".......",
                        "..#....")),
                // These maps each contain 6 squares (four small squares, a medium square, and a large square):
                Arguments.of(6, List.of(
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#")),
                Arguments.of(6, List.of(
                        "..#....",
                        "....#..",
                        ".#....#",
                        "...#...",
                        "#....#.",
                        "..#....",
                        "....#..")),
                // This map contains 5 squares:
                Arguments.of(5, List.of(
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#")),
                // This map contains 196 squares:
                Arguments.of(196, List.of(
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######"))
        );
    }

}
