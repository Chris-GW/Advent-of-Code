package de.adventofcode.chrisgw.day02;

import de.adventofcode.chrisgw.AdventOfCodePuzzleSolver;

import java.time.Year;
import java.util.ArrayList;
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
        String program = getInputLines().getFirst();
        int[][] distanceMatrix = buildWaypointDistanceMatrix();

        int totalDistance = 0;
        WaypointColor currentWaypoint = WaypointColor.RED;
        for (int i = 0; i < program.length(); i++) {
            WaypointColor nextWaypoint = WaypointColor.fromColorCode(program.charAt(i));
            int distance = distanceMatrix[currentWaypoint.ordinal()][nextWaypoint.ordinal()];
            totalDistance += distance;
            currentWaypoint = nextWaypoint;
        }
        return totalDistance;
    }


    @Override
    public Integer solveSecondPart() {
        String programStr = getInputLines().getFirst();
        List<WaypointColor> waypointProgram = new ArrayList<>(programStr.length());
        for (int i = 0; i < programStr.length(); i++) {
            var waypointColor = WaypointColor.fromColorCode(programStr.charAt(i));
            waypointProgram.add(waypointColor);
        }
        int[][] distanceMatrix = buildWaypointDistanceMatrix();

        int totalDistance = 0;
        WaypointColor currentWaypoint = WaypointColor.RED;
        while (!waypointProgram.isEmpty()) {
            int[] distanceFromCurrent = distanceMatrix[currentWaypoint.ordinal()];
            WaypointColor nextWaypoint = findFurthestWaypoint(distanceFromCurrent, waypointProgram);
            waypointProgram.remove(nextWaypoint);

            int distance = distanceFromCurrent[nextWaypoint.ordinal()];
            totalDistance += distance;
            currentWaypoint = nextWaypoint;
        }
        return totalDistance;
    }


    private WaypointColor findFurthestWaypoint(int[] distanceFromCurrent, List<WaypointColor> waypointProgram) {
        return waypointProgram.stream()
                .distinct()
                .max((o1, o2) -> {
                    int distance1 = distanceFromCurrent[o1.ordinal()];
                    int distance2 = distanceFromCurrent[o2.ordinal()];
                    return Integer.compare(distance1, distance2);
                })
                .orElseThrow();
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
