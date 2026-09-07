package decorator;

/**
 * Decorates a player with a sword
 * 
 * @author Muhammad Yaqub
 */
public class Sword extends GearAdder {

    /**
     * Adds a sword to the given player
     * 
     * @param player the player to decorate
     */
    public Sword(Player player) {
        super(player, FileReader.getLines("decorator/sword.txt"));
    }
}