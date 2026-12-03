package de.adventofcode.chrisgw.day02;

import de.adventofcode.chrisgw.AdventOfCodePuzzleSolver;

import java.time.Year;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;


/**
 * <a href="https://adventofcode.com/2026/day/2">Advent of Code - day 2</a>
 */
public class AdventOfCodeDay02 extends AdventOfCodePuzzleSolver {

    public AdventOfCodeDay02(List<String> inputLines) {
        super(Year.of(2026), 2, inputLines);
    }


    @Override
    public Integer solveFirstPart() {
        List<WaypointColor> waypointProgram = parseWaypointProgram();
        WaypointColor currentWaypoint = WaypointColor.RED;
        int totalDistance = 0;

        for (WaypointColor nextWaypoint : waypointProgram) {
            totalDistance += currentWaypoint.distanceTo(nextWaypoint);
            currentWaypoint = nextWaypoint;
        }
        return totalDistance;
    }


    @Override
    public Integer solveSecondPart() {
        List<WaypointColor> waypointProgram = new ArrayList<>(parseWaypointProgram());
        WaypointColor currentWaypoint = WaypointColor.RED;
        int totalDistance = 0;

        while (!waypointProgram.isEmpty()) {
            WaypointColor nextWaypoint = findFurthestWaypoint(waypointProgram, currentWaypoint);
            totalDistance += currentWaypoint.distanceTo(nextWaypoint);
            currentWaypoint = nextWaypoint;
            waypointProgram.remove(nextWaypoint);
        }
        return totalDistance;
    }


    private List<WaypointColor> parseWaypointProgram() {
        String programStr = getInputLines().getFirst();
        return IntStream.range(0, programStr.length())
                .mapToObj(i -> WaypointColor.fromColorCode(programStr.charAt(i)))
                .toList();
    }


    private WaypointColor findFurthestWaypoint(List<WaypointColor> waypointProgram, WaypointColor from) {
        return waypointProgram.stream()
                .distinct()
                .max(Comparator.comparingInt(from::distanceTo))
                .orElseThrow();
    }

}
