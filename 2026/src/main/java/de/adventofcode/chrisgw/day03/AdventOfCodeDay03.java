package de.adventofcode.chrisgw.day03;

import de.adventofcode.chrisgw.AdventOfCodePuzzleSolver;

import java.time.Year;
import java.util.List;
import java.util.stream.IntStream;


/**
 * <a href="https://adventofcode.com/2026/day/3">Advent of Code - day 3</a>
 */
public class AdventOfCodeDay03 extends AdventOfCodePuzzleSolver {

    public AdventOfCodeDay03(List<String> inputLines) {
        super(Year.of(2026), 3, inputLines);
    }

    private boolean[][] treeMap;


    private boolean[][] parseTreeMap() {
        boolean[][] treeMap = new boolean[getInputLines().size()][];
        for (int row = 0; row < getInputLines().size(); row++) {
            String line = getInputLines().get(row);
            treeMap[row] = new boolean[line.length()];
            for (int col = 0; col < line.length(); col++) {
                treeMap[row][col] = line.charAt(col) == '#';
            }
        }
        return treeMap;
    }


    @Override
    public Integer solveFirstPart() {
        this.treeMap = parseTreeMap();
        int squareCount = 0;
        for (int row = 0; row < treeMap.length; row++) {
            for (int col = 0; col < treeMap[row].length; col++) {
                squareCount += countSquaresStartingAt(row, col);
            }
        }
        return squareCount;
    }


    @Override
    public Integer solveSecondPart() {
        // TODO solveSecondPart
        return 0;
    }


    private int countSquaresStartingAt(int row, int col) {
        if (!hasTreeAt(row, col)) {
            return 0;
        }
        return Math.toIntExact(IntStream.iterate(1, i -> i + 1)
                .takeWhile(squareSize -> isInsideMap(row + squareSize, col + squareSize))
                .filter(squareSize -> isTreeSquare(row, col, squareSize))
                .count());
    }


    private boolean hasTreeAt(int row, int col) {
        return isInsideMap(row, col) && treeMap[row][col];
    }


    private boolean isInsideMap(int row, int col) {
        return 0 <= row && row < treeMap.length &&
                0 <= col && col < treeMap[row].length;
    }


    private boolean isTreeSquare(int row, int col, int squareSize) {
        int bottomRow = row + squareSize;
        int rightCol = col + squareSize;
        return hasTreeAt(row, col) && hasTreeAt(row, rightCol) &&
                hasTreeAt(bottomRow, col) && hasTreeAt(bottomRow, rightCol);
    }

}
