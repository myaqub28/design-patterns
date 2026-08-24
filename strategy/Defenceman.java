package strategy;
public class Defenceman extends Player {
    /**
     * Creates a defenceman
     * @param firstName defencemans first name
     * @param lastName defencemans last name
     */
    public Defenceman(String firstName, String lastName) {
        super(firstName, lastName, PlayerType.DEFENCE_MAN);
    }
    /**
     * Randomly chooses whether the defeneman will blcok or pass
     */
    public void setBehavior() {
        if (rand.nextBoolean()) {
            behavior = new BlockBehavior();
        } else {
            behavior = new PassBehavior();
        }
    }
}