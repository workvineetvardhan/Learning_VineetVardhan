package oops;



// Parent class holding properties common to any tradable stock
class MarketAsset {
    protected String ticker;
    protected double price;

    public MarketAsset(String ticker, double price) {
        this.ticker = ticker;
        this.price = price;
    }

    public void displayQuote() {
        System.out.println("[" + ticker + "] Current Price: $" + price);
    }
}

// Child class inheriting ticker, price, and displayQuote()
class DividendStock extends MarketAsset {
    private double annualDividendPerShare;

    public DividendStock(String ticker, double price, double annualDividendPerShare) {
        super(ticker, price); // Reuse parent constructor
        this.annualDividendPerShare = annualDividendPerShare;
    }

    // Extra behavior specific to dividend-paying stocks
    public void printDividendYield() {
        double yield = (annualDividendPerShare / price) * 100;
        System.out.printf("%s Dividend Yield: %.2f%%%n", ticker, yield);
    }
}

public class StockInheritance {
    public static void main(String[] args) {
        DividendStock microsoft = new DividendStock("MSFT", 420.00, 3.00);

        microsoft.displayQuote();       // Inherited from MarketAsset
        microsoft.printDividendYield(); // Defined in DividendStock
    }
}
