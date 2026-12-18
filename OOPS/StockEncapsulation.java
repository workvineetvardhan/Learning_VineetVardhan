package OOPS;


class Stock {
    // Keep internal state private so outside code can't set a negative price
    private String ticker;
    private double price;
    private int availableShares;

    public Stock(String ticker, double price, int availableShares) {
        this.ticker = ticker;
        this.price = price;
        this.availableShares = availableShares;
    }

    // Read-only getters
    public String getTicker() {
        return ticker;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableShares() {
        return availableShares;
    }

    // Controlled setter: rejects invalid market prices
    public void updatePrice(double newPrice) {
        if (newPrice <= 0) {
            System.out.println("Invalid price update for " + ticker + ". Price must be positive.");
            return;
        }
        this.price = newPrice;
        System.out.println(ticker + " price updated to $" + price);
    }

    // Business rule enforced inside the class before deducting shares
    public void buyShares(int quantity) {
        if (quantity <= 0 || quantity > availableShares) {
            System.out.println("Order rejected: Cannot buy " + quantity + " shares of " + ticker);
            return;
        }
        availableShares -= quantity;
        System.out.println("Bought " + quantity + " shares of " + ticker + ". Remaining: " + availableShares);
    }
}

public class StockEncapsulation {
    public static void main(String[] args) {
        Stock apple = new Stock("AAPL", 190.50, 100);

        apple.updatePrice(-15.0);   // Blocked by validation
        apple.updatePrice(195.00);  // Allowed
        apple.buyShares(25);        // Updates internal share count safely
        apple.buyShares(200);       // Blocked because only 75 are left
    }
}

