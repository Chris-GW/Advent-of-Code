package de.adventofcode.chrisgw.day01;

import de.adventofcode.chrisgw.AdventOfCodePuzzleSolver;

import java.time.Year;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <a href="https://adventofcode.com/2026/day/1">Advent of Code - day 1</a>
 */
public class AdventOfCodeDay01 extends AdventOfCodePuzzleSolver {

    public AdventOfCodeDay01(List<String> inputLines) {
        super(Year.of(2026), 1, inputLines);
    }


    @Override
    public Integer solveFirstPart() {
        return solve((a, b) -> Long.compare(b.getValue(), a.getValue()));
    }


    @Override
    public Integer solveSecondPart() {
        return solve(Comparator.comparingLong(Entry::getValue));
    }


    private int solve(Comparator<Map.Entry<Integer, Long>> comparator) {
        return countOccurrencesById()
                .entrySet()
                .stream()
                .sorted(comparator)
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce((left, right) -> left * right)
                .orElse(0);
    }


    private Map<Integer, Long> countOccurrencesById() {
        return inputLines()
                .mapToInt(Integer::parseInt)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

}
