package observer;

/**
 * The subject role of the design pattern.
 * So anything that observers can register with.
 * In order to be notified of stock price changes must implent this interface.
 * 
 * @author Muhammad Yaqub
 */
public interface Subject {

    /**
     * Registers an observer to be notified of future stock updates
     * 
     * @param observer the observer to register
     */
    void registerObserver(Observer observer);

    /**
     * Removes a previously registered observer so it no longer recieves updates/
     * 
     * @param observer the observer to remove
     */
    void removeObserver(Observer observer);


    /**
     * Notifies all registered observers that a stock changed
     * 
     * @param stock the stock that changed
     * @param direction whether the stocks price went up or down
     */
    void notifyObservers(Stock stock, Direction direction);
}