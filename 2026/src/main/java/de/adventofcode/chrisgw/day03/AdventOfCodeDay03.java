package de.adventofcode.chrisgw.day03;

import de.adventofcode.chrisgw.AdventOfCodePuzzleSolver;

import java.time.Year;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;


/**
 * <a href="https://adventofcode.com/2026/day/3">Advent of Code - day 3</a>
 */
public class AdventOfCodeDay03 extends AdventOfCodePuzzleSolver {

    public AdventOfCodeDay03(List<String> inputLines) {
        super(Year.of(2026), 3, inputLines);
    }

    private Set<GridCell> treeCells = new HashSet<>();
    private GridCell bottomRight = new GridCell(0, 0);


    private void parseTreeMap() {
        this.treeCells = new HashSet<>();
        for (int row = 0; row < getInputLines().size(); row++) {
            String line = getInputLines().get(row);
            for (int col = 0; col < line.length(); col++) {
                if (line.charAt(col) == '#') {
                    GridCell treeCell = new GridCell(row, col);
                    this.treeCells.add(treeCell);
                }
            }
        }
        int rowMax = this.treeCells.stream().mapToInt(GridCell::row).max().orElse(0);
        int colMax = this.treeCells.stream().mapToInt(GridCell::col).max().orElse(0);
        this.bottomRight = new GridCell(rowMax, colMax);
    }


    @Override
    public Integer solveFirstPart() {
        parseTreeMap();
        int squareCount = 0;
        for (GridCell treeCell : treeCells) {
            squareCount += countSquaresStartingAt(treeCell);
        }
        return squareCount;
    }


    @Override
    public Integer solveSecondPart() {
        parseTreeMap();

        int squareCount = 0;

        for (GridCell a : treeCells) {
            for (GridCell c : treeCells) {
                if (a.equals(c)) {
                    continue;
                }

                int dx = c.col() - a.col();
                int dy = c.row() - a.row();

                int bx2 = a.col() + c.col() - dy;
                int by2 = a.row() + c.row() + dx;

                int dx2 = a.col() + c.col() + dy;
                int dy2 = a.row() + c.row() - dx;

                if (bx2 % 2 != 0 || by2 % 2 != 0 ||
                        dx2 % 2 != 0 || dy2 % 2 != 0) {
                    continue;
                }

                GridCell b = new GridCell(by2 / 2, bx2 / 2);
                GridCell d = new GridCell(dy2 / 2, dx2 / 2);

                if (treeCells.contains(b) && treeCells.contains(d)) {
                    squareCount++;
                }
            }
        }

        return squareCount / 4;
    }


    private int countSquaresStartingAt(GridCell treeCell) {
        if (!hasTreeAt(treeCell)) {
            return 0;
        }
        return Math.toIntExact(IntStream.range(1, Integer.MAX_VALUE)
                .takeWhile(squareSize -> {
                    int row = treeCell.row + squareSize;
                    int col = treeCell.col + squareSize;
                    return isInsideMap(new GridCell(row, col));
                })
                .filter(squareSize -> isTreeSquare(treeCell, squareSize))
                .count());
    }


    private boolean hasTreeAt(GridCell gridCell) {
        return treeCells.contains(gridCell);
    }


    private boolean isInsideMap(GridCell gridCell) {
        return 0 <= gridCell.row && gridCell.row <= bottomRight.row &&
                0 <= gridCell.col && gridCell.col <= bottomRight.col;
    }


    private boolean isTreeSquare(GridCell treeCell, int squareSize) {
        int bottomRow = treeCell.row + squareSize;
        int rightCol = treeCell.col + squareSize;
        return hasTreeAt(treeCell)
                && hasTreeAt(new GridCell(treeCell.row, rightCol))
                && hasTreeAt(new GridCell(bottomRow, treeCell.col))
                && hasTreeAt(new GridCell(bottomRow, rightCol));
    }


    private record GridCell(int row, int col) {

    }

}
