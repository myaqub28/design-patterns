package strategy;

/**
 * Represents the puck being passed around
 */
public class PassBehavior implements Behavior{
    /**
     * Returns the message of it being passed and the picture
     */
    public String play() {
        return "Passes the puck!!!\n"
                + " O                 O\n"
                + "/|\\      o        /|\\\n"
                + "/ \\ __          __/ \\\n";
    }
}