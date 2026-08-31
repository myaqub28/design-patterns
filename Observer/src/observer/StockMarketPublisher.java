package observer;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * The concrete subject of the design pattern. Keeps track of all tracked
 * stocks and all registered observers, and notifies observers whenever
 * a stocks price is updated
 * 
 * @author Muhammad Yaqub
 */
public class StockMarketPublisher implements Subject {
    private ArrayList<Observer> observers;
    private HashMap<String, Stock> stocks;

    /**
     * Creates a new StockMarketPublisher with no stocks or observers yet.
     */
    public StockMarketPublisher() {
        observers = new ArrayList<Observer>();
        stocks = new HashMap<String, Stock>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Adds a new stock to the market
     * 
     * @param symbol the symbol of the stock like AAPL
     * @param companyName the full name of the company
     * @param sector the sector the company belongs to
     * @param price the starting price of the stock
     */
    public void addStock(String symbol, String companyName, Sector sector, double price) {
        stocks.put(symbol, new Stock(symbol, companyName, sector, price));
    }

    /**
     * Updates the price of an existing stock by the given change
     * then notifies all registered observers of the update
     * 
     * @param symbol the symbol of the stock to update
     * @param change the amount to change the price by
     * a positive is a increase, negative is decrease
     */
    public void updateStock(String symbol, double change) {
        Stock stock = stocks.get(symbol);
        if (stock == null) {
            return;
        }

        stock.updatePrice(change);
        Direction direction = (change >= 0) ? Direction.UP : Direction.DOWN;
        notifyObservers(stock, direction);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void notifyObservers(Stock stock, Direction direction) {
        for (Observer observer : observers) {
            observer.update(stock, direction);
        }
    }
}