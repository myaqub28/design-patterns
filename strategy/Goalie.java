package strategy;

public class Goalie extends Player {
    /**
     * Creates a goalie
     * @param firstName goalies first name
     * @param lastName goalies last name
     */
    public Goalie(String firstName, String lastName) {
        super(firstName, lastName, PlayerType.GOALIE);
    }
    /**
     * Gives the goalie the block behavior
     */
    public void setBehavior() {
        behavior = new BlockGoalBehavior();
    }
}