package de.adventofcode.chrisgw.day02;

import de.adventofcode.chrisgw.AdventOfCodePuzzleSolver;

import java.time.Year;
import java.util.Iterator;
import java.util.List;


/**
 * <a href="https://adventofcode.com/2026/day/2">Advent of Code - day 2</a>
 */
public class AdventOfCodeDay02 extends AdventOfCodePuzzleSolver {

    public AdventOfCodeDay02(List<String> inputLines) {
        super(Year.of(2026), 2, inputLines);
    }


    @Override
    public Integer solveFirstPart() {
        int[][] distanceMatrix = buildWaypointDistanceMatrix();

        String program = getInputLines().getFirst();
        WaypointColor currentWaypoint = WaypointColor.RED;
        int totalDistance = 0;
        for (int i = 0; i < program.length(); i++) {
            WaypointColor nextWaypoint = WaypointColor.fromColorCode(program.charAt(i));
            int distance = distanceMatrix[currentWaypoint.ordinal()][nextWaypoint.ordinal()];
            totalDistance += distance;
            currentWaypoint = nextWaypoint;
        }
        return totalDistance;
    }

    private static int[][] buildWaypointDistanceMatrix() {
        int size = WaypointColor.values().length;
        int[][] distanceMatrix = new int[size][size];
        for (int from = 0; from < size; from++) {
            for (int to = 0; to < distanceMatrix[from].length; to++) {
                int rotatedIndex = to - from - 1 + size;
                distanceMatrix[from][to] = rotatedIndex % size + 1;
            }
        }
        return distanceMatrix;
    }


    @Override
    public Integer solveSecondPart() {
        // TODO solveSecondPart
        return 0;
    }


    private Iterator<Character> parseRobotProgram(String program) {
        return new Iterator<>() {

            private int index = 0;

            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public Character next() {
                char nextWaypointColor = program.charAt(index);
                index = (index + 1) % program.length();
                return nextWaypointColor;
            }
        };
    }

}
