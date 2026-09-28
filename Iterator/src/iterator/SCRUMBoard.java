package iterator;

/**
 * Represents a SCRUM board with ToDo, Doing, and Done ticket lists
 * 
 * @author Muhammad Yaqub
 */
public class SCRUMBoard {
    private String projectName;
    private TaskList todo;
    private TaskList doing;
    private TaskList done;

    /**
     * Creates a SCRUM board for the given project
     * 
     * @param projectName the name of the project
     */
    public SCRUMBoard(String projectName) {
        this.projectName = projectName;
        todo = new TaskList("ToDo");
        doing = new TaskList("Doing");
        done = new TaskList("Done");
    }

    /**
     * Adds a new ticket to the ToDo list
     * 
     * @param name the name of the ticket
     * @param teamMember the person assigned to the ticket
     * @param difficulty the difficulty of the ticket
     */
    public void addTicket(String name, String teamMember, Difficulty difficulty) {
        todo.addTicket(name, teamMember, difficulty);
    }

    /**
     * Moves a ticket from ToDo to Doing
     * 
     * @param name the name of the ticket to start
     * @return true if the ticket was found and moved
     */
    public boolean startTicket(String name) {
        Ticket ticket = todo.getTicket(name);

        if (ticket == null) {
            return false;
        }

        doing.addTicket(ticket);
        return true;
    }

    /**
     * Moves a ticket from Doing to Done
     * 
     * @param name the name of the ticket to finish
     * @return true if the ticket was found and moved
     */
    public boolean finishTicket(String name) {
        Ticket ticket = doing.getTicket(name);

        if (ticket == null) {
            return false;
        }

        done.addTicket(ticket);
        return true;
    }

    /**
     * Returns the formatted SCRUM board
     * 
     * @return the formatted board
     */
    @Override
    public String toString() {
        return "****** " + projectName + "******\n"
        + todo + "\n"
        + doing + "\n"
        + done;
    }
}