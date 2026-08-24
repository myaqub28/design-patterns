package strategy;

public class BlockGoalBehavior implements Behavior {
    /**
     * Returns a the goalie being blocked message and the picture
     */
    public String play() {
        return "Blocks the goal!!!\n"
                + " O                     +------+\n"
                + "/|\\                   | GOAL |\n"
                + "/ \\__      x          +------+\n";
    }
}