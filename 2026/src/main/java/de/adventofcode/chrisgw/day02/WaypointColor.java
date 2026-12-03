package de.adventofcode.chrisgw.day02;


public enum WaypointColor {

    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');


    private final char colorCode;


    WaypointColor(char colorCode) {
        this.colorCode = colorCode;
    }

    public static WaypointColor fromColorCode(char colorCode) {
        for (WaypointColor waypointColor : values()) {
            if (waypointColor.colorCode == colorCode) {
                return waypointColor;
            }
        }
        throw new IllegalArgumentException("Invalid color code: " + colorCode);
    }


    public char getColorCode() {
        return colorCode;
    }


    public int distanceTo(WaypointColor toWaypoint) {
        int from = this.ordinal();
        int to = toWaypoint.ordinal();
        int size = WaypointColor.values().length;
        int rotatedIndex = to - from - 1 + size;
        return rotatedIndex % size + 1;
    }


    @Override
    public String toString() {
        return String.valueOf(getColorCode());
    }

}
