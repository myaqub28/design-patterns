package decorator;

import java.util.ArrayList;

/**
 * Represents a player with a name and ASCII art
 * 
 * @author Muhammad Yaqub
 */
public abstract class Player {

    protected String name;
    protected ArrayList<String> character;

    /**
     * Creates a player with the given character art and name
     * 
     * @param character the ASCII art of the player
     * @param name the name of the player
     */
    public Player(ArrayList<String> character, String name) {
        this.character = character;
        this.name = name;
    }

    /**
     * Gets the players name
     * 
     * @return the name of the player
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the players character art as a string
     * 
     * @return the ASCII art of the player
     */
    @Override public String toString() {
        StringBuilder output = new StringBuilder();
        for (String line : character) {
            output.append(line).append("\n");
        }
        return output.toString();
    }
}