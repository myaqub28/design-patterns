package decorator;

/**
 * Decorates a player witha  shield
 * 
 * @author Muhammad Yaqub
 */
public class Shield extends GearAdder {
    /**
     * Adds a shield to the given player
     * 
     * @param player the player to decorate
     */
    public Shield(Player player) {
        super(player, FileReader.getLines("decorator/shield.txt"));
    }
}