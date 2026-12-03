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


    @Override
    public String toString() {
        return String.valueOf(getColorCode());
    }

}
