package OOPS;



class Order {
    protected String ticker;
    protected int shares;

    public Order(String ticker, int shares) {
        this.ticker = ticker;
        this.shares = shares;
    }

    // Base method that subclasses will override
    public void execute() {
        System.out.println("Executing generic order for " + shares + " shares of " + ticker);
    }
}

class MarketOrder extends Order {
    public MarketOrder(String ticker, int shares) {
        super(ticker, shares);
    }

    @Override
    public void execute() {
        System.out.println("MARKET ORDER: Buying " + shares + " shares of " + ticker + " immediately at best available price.");
    }
}

class LimitOrder extends Order {
    private double maxPrice;

    public LimitOrder(String ticker, int shares, double maxPrice) {
        super(ticker, shares);
        this.maxPrice = maxPrice;
    }

    @Override
    public void execute() {
        System.out.println("LIMIT ORDER: Queued " + shares + " shares of " + ticker + " only if price <= $" + maxPrice);
    }
}

public class StockPolymorphism {
    public static void main(String[] args) {
        // Same reference type (Order), different actual objects at runtime
        Order[] orderQueue = {
            new MarketOrder("NVDA", 10),
            new LimitOrder("TSLA", 5, 240.00)
        };

        // The JVM picks the right execute() implementation for each order
        for (Order order : orderQueue) {
            order.execute();
        }
    }
}

