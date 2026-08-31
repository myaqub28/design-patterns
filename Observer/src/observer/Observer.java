package observer;

/**
 * The observer role of the design pattern. Every trading app registers
 * itself with a subject and is notified when a stocks price changes
 * An observer only needs to tell this class which sector it cares about
 * and which color to print itself in
 * all of the update and printing logic is here
 * 
 * @author Muhammad Yaqub
 */
public abstract class Observer {

    private String name;
    private Sector sector;
    private String color;

    /**
     * Creates a new observer and registers it with the given publisher
     * 
     * @param publisher the subject to register with
     * @param name the display na,e of this trading app
     * @param sector the sector this trading app is interested in
     * @param color the color code used when printing this apps updates
     */
    public Observer(Subject publisher, String name, Sector sector, String color) {
        this.name = name;
        this.sector = sector;
        this.color = color;
        publisher.registerObserver(this);
        System.out.println(name + " is monitoring the market.");
    }

    /**
     * Called by the subject when a stock changes
     * Only stocks in this observers sector are printed
     * everything else is ignored
     * 
     * @param stock the stock that changed
     * @param direction whether the stock went up or down
     */
    public void update(Stock stock, Direction direction) {
        if (stock.getSector() != this.sector) {
            return;
        }

        String arrow = buildArrow(direction);
        String reset = "\u001B[0m";
        System.out.printf("%s[%s]%s %s (%s): %s $%.2f%n",
        color, name, reset, stock.getSymbol(), stock.getCompanyName(), arrow, stock.getPrice());
    }

    /**
     * Builds a colord up/down arrow for the given direction
     * 
     * @param direction the direction the stock moved
     * @return a colored arrow string with its color reset at the end
     */
    private String buildArrow(Direction direction) {
        String reset = "\u001B[0m";
        if (direction == Direction.UP) {
            return "\u001B[32m" + "\u25B2" + reset;
        } else {
            return "\u001B[31m" + "\u25BC" + reset;
        }
    }
}