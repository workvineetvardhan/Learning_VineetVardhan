package oops;



class TradeOrder {
    private String ticker;
    private int shares;
    private double limitPrice;
    private String orderType;

    // 1. Default (No-Arg) Constructor
    // Used when you want a safe placeholder object with sensible defaults.
    public TradeOrder() {
        // Calling the 4-parameter constructor below using this(...) avoids duplicating setup code
        this("UNKNOWN", 0, 0.0, "MARKET");
        System.out.println("-> Default constructor called");
    }

    // 2. Parameterized Constructor (Market Order - no limit price needed)
    // Constructor overloading: same name, different parameter list.
    public TradeOrder(String ticker, int shares) {
        this(ticker, shares, 0.0, "MARKET");
        System.out.println("-> Market order constructor called for " + ticker);
    }

    // 3. Full Parameterized Constructor (Limit Order)
    // This is the "master" constructor that validates and assigns all fields.
    public TradeOrder(String ticker, int shares, double limitPrice, String orderType) {
        if (shares < 0) {
            System.out.println("Warning: Negative shares detected. Defaulting to 0.");
            shares = 0;
        }
        this.ticker = ticker;
        this.shares = shares;
        this.limitPrice = limitPrice;
        this.orderType = orderType;
    }

    // 4. Copy Constructor
    // Creates a brand-new independent object with the exact same state as an existing one.
    // (In Java, unlike C++, you write this manually since there's no built-in copy constructor.)
    public TradeOrder(TradeOrder existingOrder) {
        this.ticker = existingOrder.ticker;
        this.shares = existingOrder.shares;
        this.limitPrice = existingOrder.limitPrice;
        this.orderType = existingOrder.orderType;
        System.out.println("-> Copy constructor cloned order for " + this.ticker);
    }

    public void printOrder() {
        System.out.printf("Order: %-8s | Shares: %-4d | Type: %-6s | Limit: $%.2f%n",
                ticker, shares, orderType, limitPrice);
    }
}

public class StockConstructors {
    public static void main(String[] args) {
        // Usage 1: Default constructor (creates a blank/default order)
        TradeOrder emptyOrder = new TradeOrder();
        emptyOrder.printOrder();

        // Usage 2: Overloaded constructor for a simple market order
        TradeOrder marketBuy = new TradeOrder("INFY", 25);
        marketBuy.printOrder();

        // Usage 3: Full constructor for a specific limit order
        TradeOrder limitBuy = new TradeOrder("TCS", 10, 4150.50, "LIMIT");
        limitBuy.printOrder();

        // Usage 4: Copy constructor (e.g., duplicating a previous order as a template)
        TradeOrder repeatedOrder = new TradeOrder(limitBuy);
        repeatedOrder.printOrder();
    }
}
