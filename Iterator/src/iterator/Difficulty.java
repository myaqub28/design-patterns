package iterator;

/**
 * Represents the difficulty level of a project ticket
 * 
 * @author Muhammad Yaqub
 */
public enum Difficulty {
    HARD("\u001B[31m"), MEDIUM("\u001B[32m"), EASY("\u001B[33m");
    public final String ASCII;

    /**
     * Creates a difficulty level with its display color
     * 
     * @param ascii the ANSI color code for this difficulty
     */
    private Difficulty(String ascii) {
        ASCII = ascii;
    }
}