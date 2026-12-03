package de.adventofcode.chrisgw.day02;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static de.adventofcode.chrisgw.TestUtils.readAllLinesOfClassPathResource;
import static org.junit.jupiter.api.Assertions.assertEquals;


class AdventOfCodeDay02Test {


    @Test
    void solveAocPuzzle_firstPart_example() {
        Map<String, Integer> testCases = Map.of(
                "obbvb", 16,
                "roygbv", 11,
                "vbgyor", 30,
                "vvvvvv", 35);
        testCases.forEach((input, expectedResult) -> {
            int result = new AdventOfCodeDay02(List.of(input)).solveFirstPart();
            assertEquals(expectedResult, result, "firstPart example");
        });
    }

    @Test
    void solveAocPuzzle_firstPart_myPuzzleInput() {
        List<String> inputLines = readAllLinesOfClassPathResource("/puzzleInputDay02.txt");
        int result = new AdventOfCodeDay02(inputLines).solveFirstPart();
        assertEquals(3697, result, "firstPart myPuzzleInput");
    }


    @Test
    void solveAocPuzzle_secondPart_example() {
        int result = new AdventOfCodeDay02(List.of("obbvb")).solveSecondPart();
        assertEquals(1, result, "secondPart example");
    }

    @Test
    void solveAocPuzzle_secondPart_myPuzzleInput() {
        List<String> inputLines = readAllLinesOfClassPathResource("/puzzleInputDay02.txt");
        int result = new AdventOfCodeDay02(inputLines).solveSecondPart();
        assertEquals(1, result, "secondPart myPuzzleInput");
    }

}
