package observer;

/**
 * A trading app observer that only cares about FINANCE stocks
 * 
 * @author Muhammad Yaqub
 */
public class FinanceTradingApp extends Observer {

    /**
     * Creates a new FinanceTradingApp and register it witht he given publisher
     * 
     * @param publisher the subject to register with
     * @param name the display name of this trading app
     */
    public FinanceTradingApp(Subject publisher, String name) {
        super(publisher, name, Sector.FINANCE, "\u001B[35m");
    }
}