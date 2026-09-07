package decorator;

/**
 * Represents a warrior loaded from the warrior text file
 * 
 * @author Muhammad Yaqub
 */
public class Warrior extends Player {
    /**
     * Creates a warrior with the given name.
     * 
     * @param name the name of the warrior
     */
    public Warrior(String name) {
        super(FileReader.getLines("decorator/warrior.txt"), name);
    }
}