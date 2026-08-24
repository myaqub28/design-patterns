package strategy;

public class Forward extends Player {
    /**
     * Creates a forward
     * @param firstName forwards first name
     * @param lastName forwards last name
     */
    public Forward(String firstName, String lastName) {
        super(firstName, lastName, PlayerType.FORWARD);
    }
    /**
     * Randomly chooses whether the forward will pass or shoot the puck
     */
    public void setBehavior() {
        if (rand.nextBoolean()) {
            behavior = new PassBehavior();
        } else {
            behavior = new ShootBehavior();
        }
    }
}