package strategy;

import java.util.Random;

public abstract class Player {
    private String firstName;
    private String lastName;
    protected Behavior behavior;
    protected Random rand;
    protected PlayerType playerType;

    /**
     * Creates a new player with a name and position
     * @param firstName is the first name of the player
     * @param lastName is the last name of the player
     * @param playerType players position
     */
    public Player(String firstName, String lastName, PlayerType playerType) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.playerType = playerType;
        rand = new Random();
    }
    /**
     * Chooses the players behavior
     */
    public abstract void setBehavior();

    /**
     * Makes the player perform a play
     */
    public String play() {
        setBehavior();
        return behavior.play();
    }
    /**
     * returns the players position and name
     */
    public String toString() {
        return playerType.label + ": " + firstName + " " + lastName;
    }
    /**
     * Gets players position
     */
    public PlayerType getPlayerType() {
        return playerType;
    }
}