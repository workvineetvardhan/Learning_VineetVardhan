// File: ThisAndSuperDemo.java

// Parent class representing any basic tradable stock
class BaseStock {
    protected String ticker;
    protected double price;

    // Parent constructor
    public BaseStock(String ticker, double price) {
        // 'this.ticker' refers to the object's field; 'ticker' refers to the parameter
        this.ticker = ticker;
        this.price = price;
        System.out.println("[BaseStock] Initialized " + this.ticker + " at $" + this.price);
    }

    public void displayInfo() {
        System.out.println("Base Quote -> " + this.ticker + ": $" + this.price);
    }
}

// Child class representing a stock with an exchange fee or dividend
class PremiumStock extends BaseStock {
    // Field with the exact same name as parent's 'price' to show shadowing (rare in real code, useful for learning)
    private double price;
    private double annualDividend;

    // Overloaded constructor #1: defaults dividend to 0.0
    public PremiumStock(String ticker, double marketPrice) {
        // Usage 1 of 'this()': calls another constructor in the SAME class (must be the first line)
        this(ticker, marketPrice, 0.0);
        System.out.println("[PremiumStock] 2-arg constructor finished.");
    }

    // Overloaded constructor #2: full setup
    public PremiumStock(String ticker, double marketPrice, double annualDividend) {
        // Usage 1 of 'super()': calls the PARENT class constructor (must be the first line)
        super(ticker, marketPrice);

        // Usage 2 of 'this': resolves naming conflict between field and parameter
        this.annualDividend = annualDividend;
        // Local child price (say, net price after a flat $1.50 broker fee)
        this.price = marketPrice + 1.50;
    }

    // Usage 3 of 'this': returning the current object to allow method chaining
    public PremiumStock updateDividend(double newDividend) {
        this.annualDividend = newDividend;
        return this;
    }

    @Override
    public void displayInfo() {
        // Usage 2 of 'super': calls the parent's version of an overridden method
        super.displayInfo();

        // Usage 3 of 'super': accesses parent's shadowed field vs. child's own field via 'this'
        System.out.println("  Parent market price (super.price): $" + super.price);
        System.out.println("  Child price w/ fee  (this.price) : $" + this.price);
        System.out.println("  Annual Dividend                  : $" + this.annualDividend);
    }

    public void logToBroker() {
        // Usage 4 of 'this': passing the current object itself to another method
        BrokerLogger.log(this);
    }
}

class BrokerLogger {
    public static void log(PremiumStock stock) {
        System.out.println("[Logger] Recorded stock object: " + stock.ticker + "\n");
    }
}

public class ThisAndSuperDemo {
    public static void main(String[] args) {
        // Triggers: 2-arg PremiumStock -> this(...) -> 3-arg PremiumStock -> super(...) -> BaseStock
        PremiumStock tcs = new PremiumStock("TCS", 4100.00);

        // Chaining works because updateDividend() returns 'this'
        tcs.updateDividend(55.00).displayInfo();
        tcs.logToBroker();
    }
}
