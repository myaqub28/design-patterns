package iterator;

/**
 * Represents one ticket on a SCRUM board
 * 
 * @author Muhammad Yaqub
 */
public class Ticket {
    private String name;
    private String teamMember;
    private Difficulty difficulty;

    /**
     * Creates a ticket with its name, assigned team member, and difficulty
     * 
     * @param name the name of the ticket
     * @param teamMember the person assigned to the ticket
     * @param difficulty the difficulty of the ticket
     */

    public Ticket(String name, String teamMember, Difficulty difficulty) {
        this.name = name;
        this.teamMember = teamMember;
        this.difficulty = difficulty;
    }

    /**
     * Gets the name of this ticket
     * 
     * @return the ticket name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns this ticket formatted for the SCRUM board
     * 
     * @return the formatted ticket information
     */
    @Override
    public String toString() {
        String difficultyName = difficulty.toString().charAt(0)
        + difficulty.toString().substring(1).toLowerCase();

        return difficulty.ASCII + name + "(Difficulty: " + difficultyName
        + ") - " + teamMember + "\u001B[0m";
    }
}