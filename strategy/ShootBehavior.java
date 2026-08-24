package strategy;

/**
 * Returns the shooting message and picture
 */
public class ShootBehavior implements Behavior {
public String play() {
    return "Shoots at the Goal!!!\n"
            + " O                    +------+\n"
            + "/|\\      o ------->   | GOAL |\n"
            + "/ \\__                 +------+\n";
}
}