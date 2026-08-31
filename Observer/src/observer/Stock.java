package observer;

/**
 * Represents a single stock being tracked by the stock market publisher
 * 
 * @author Muhammad Yaqub
 */
public class Stock {
    private String symbol;
    private String companyName;
    private Sector sector;
    private double price;
    
    /**
     * Creates a new stock
     * 
     * @param symbol the symbol of the stock like AAPL
     * @param companyName the full name of the company like Apple instead of AAPL
     * @param sector the sector the company belongs to
     * @param price the starting price of the stock
     */
    public Stock(String symbol, String companyName, Sector sector, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.sector = sector;
        this.price = price;
    }

    /**
     * Updates the stocks price by the given amount
     * increases the price, a negative delta decreases it
     * 
     * @param delta the amount to change the price by
     */
    public void updatePrice(double delta) {
        this.price += delta;
    }

    /**
     * @return the symbol of the stock
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * @return the full name of the company
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * @return the sector this stock belongs to
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * @return the current price of the stock
     */
    public double getPrice() {
        return price;
    }
}