package observer;

/**
 * A trading app observer that only cares about TECHNOLOGY stocks
 * 
 * @author Muhammad Yaqub
 */
public class TechTradingApp extends Observer {

    /**
     * Creates a new TechTradingApp and registers it with the given publisher
     * 
     * @param publisher the subject to register with
     * @param name the display name of this trading app
     */
    public TechTradingApp(Subject publisher, String name) {
        super(publisher, name, Sector.TECHNOLOGY, "\u001B[36m");
    }
}