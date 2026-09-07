package decorator;

/**
 * Decorates a player with armor
 * 
 * @author Muhammad Yaqub
 */
public class Armor extends GearAdder {
    /**
     * Adds armor to the given player
     * 
     * @param player the player to decorate
     */
    public Armor(Player player) {
        super(player, FileReader.getLines("decorator/armor.txt"));
    }
}