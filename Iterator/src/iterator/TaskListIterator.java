package iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Iterates through the tickets in a task list
 * 
 * @author Muhammad Yaqub
 */
public class TaskListIterator implements Iterator<Ticket> {
    private Ticket[] tickets;
    private int position;
    
        /**
         * Creates an iterator for the given ticket array
         * 
         * @param tickets the tickets to iterate through
         */
        public TaskListIterator(Ticket[] tickets) {
            this.tickets = tickets;
            position = 0;
        }

        /**
         * Checks whether another ticket is available
         * 
         * @return true when another ticket exists
         */
        @Override
        public boolean hasNext() {
            return position < tickets.length && tickets[position] != null;
        }
        /**
         * Returns the next ticket in the list
         * 
         * @return the next ticket
         */
        @Override
        public Ticket next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            return tickets[position++];
        }
}