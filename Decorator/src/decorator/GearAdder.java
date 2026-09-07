package decorator;

import java.util.ArrayList;

/**
 * Decorates a player by adding gear to the players character art
 * 
 * @author Muhammad Yaqub
 */
public abstract class GearAdder extends Player {
    /**
     * Creates a decorator around a player and adds the specified gear
     * 
     * @param player the player to decorate
     * @param gear the ASCII art for the gear
     */
    public GearAdder(Player player, ArrayList<String> gear) {
        super(new ArrayList<String>(player.character), player.getName());
        addGear(gear);
    }

    /**
     * Layers non space gear characters on top of the existing player art
     * 
     * @param gear the ASCII art for the gear
     */
    protected void addGear(ArrayList<String> gear) {
        for (int i = 0; i < character.size() && i < gear.size(); i++) {
            String playerLine = character.get(i);
            String gearLine = gear.get(i);
            StringBuilder updatedLine = new StringBuilder();
            int longestLine = Math.max(playerLine.length(), gearLine.length());

            for (int j = 0; j < longestLine; j++) {
                char playerCharacter = j < playerLine.length()
                ? playerLine.charAt(j) : ' ';
                char gearCharacter = j < gearLine.length()
                ? gearLine.charAt(j) : ' ';

                if (gearCharacter == ' ') {
                    updatedLine.append(playerCharacter);
                } else {
                    updatedLine.append(gearCharacter);
                }
            }
            character.set(i, updatedLine.toString());
        }
    }
}