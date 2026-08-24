package strategy;

public class BlockBehavior implements Behavior {
    /**
     * Returns the blocking picture and message
     */
    public String play() {
        return "Blocks his opponent!!!\n"
                + " O        o       O\n"
                + "/|\\__     |    __/|\\\n"
                + "/ \\  \\___X___/   / \\\n";
    }
}