package oops;


// Abstract blueprint: defines WHAT a brokerage must do, not HOW it connects to the exchange
abstract class Brokerage {
    protected String brokerName;

    public Brokerage(String brokerName) {
        this.brokerName = brokerName;
    }

    // Subclasses must implement the actual execution pipeline
    public abstract void placeOrder(String ticker, int shares);

    // Shared helper available to all brokerages
    public void printReceipt(String ticker, int shares) {
        System.out.println("[" + brokerName + "] Receipt logged for " + shares + "x " + ticker + "\n");
    }
}

class RetailBroker extends Brokerage {
    public RetailBroker(String brokerName) {
        super(brokerName);
    }

    @Override
    public void placeOrder(String ticker, int shares) {
        // Internal routing, compliance checks, and API calls stay hidden here
        System.out.println("[" + brokerName + "] Routing retail order via exchange gateway: " + shares + "x " + ticker);
        printReceipt(ticker, shares);
    }
}

class InstitutionalBroker extends Brokerage {
    public InstitutionalBroker(String brokerName) {
        super(brokerName);
    }

    @Override
    public void placeOrder(String ticker, int shares) {
        System.out.println("[" + brokerName + "] Splitting block order across dark pools: " + shares + "x " + ticker);
        printReceipt(ticker, shares);
    }
}

public class StockAbstraction {
    public static void main(String[] args) {
        // Caller only interacts with the simple placeOrder() contract
        Brokerage retail = new RetailBroker("Groww");
        Brokerage institutional = new InstitutionalBroker("Goldman Desk");

        retail.placeOrder("INFY", 15);
        institutional.placeOrder("RELIANCE", 50000);
    }
}

