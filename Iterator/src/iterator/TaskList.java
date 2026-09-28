package iterator;

/**
 * Stores the tickets in one section of a SCRUM board
 * 
 * @author Muhammad Yaqub
 */
public class TaskList {
    private Ticket[] tickets;
    private int count;
    private String name;

    /**
     * Creates an empty task list with the given name
     * 
     * @param name the name of the task list
     */
    public TaskList(String name) {
        this.name = name;
        tickets = new Ticket[10];
        count = 0;
    }

    /**
     * Creates and adds a ticket to this list
     * 
     * @param name the name of the ticket
     * @param teamMember the person assigned to the ticket
     * @param difficulty the difficulty of the ticket
     */
    public void addTicket(String name, String teamMember, Difficulty difficulty) {
        addTicket(new Ticket(name, teamMember, difficulty));
    }

    /**
     * Adds an existing ticket to this list
     * 
     * @param ticket the ticket to add
     */
    public void addTicket(Ticket ticket) {
        if (ticket != null && count < tickets.length) {
            tickets[count] = ticket;
            count++;
        }
    }

    /**
     * Finds, removes, and returns a ticket with the given name
     * 
     * @param name the name of the ticket to find
     * @return the matching ticket, or null if no match exists
     */
    public Ticket getTicket(String name) {
        if (name == null) {
            return null;
        }

        for (int i = 0; i < count; i++) {
            if (tickets[i].getName().equals(name)) {
                Ticket ticket = tickets[i];

                for (int j = i; j < count - 1; j++) {
                    tickets[j] = tickets[j + 1];
                }

                tickets[count - 1] = null;
                count--;
                return ticket;
            }
        }

        return null;
    }

    /**
     * Creates an iterator for this task list
     * 
     * @return an iterator for the tickets in this list
     */
    public TaskListIterator createIterator() {
        return new TaskListIterator(tickets);
    }

    /**
     * Returns this task list and all of its tickets
     * 
     * @return the formatted task list
     */
    @Override
    public String toString() {
        String result = name + ":\n";
        TaskListIterator iterator = createIterator();

        while (iterator.hasNext()) {
            result += "- " + iterator.next() + "\n";
        }

        return result;
    }
}