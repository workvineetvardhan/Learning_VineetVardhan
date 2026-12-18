package OOPS;

// File: StockExceptionDemo.java

// 1. Custom Checked Exception
// Extending 'Exception' makes it a CHECKED exception:
// the compiler forces callers to either handle it with try-catch or declare 'throws'.
class InsufficientFundsException extends Exception {
    private final double shortfall;

    public InsufficientFundsException(String message, double shortfall) {
        super(message); // Pass the error message to the parent Exception class
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}

// 2. Custom Unchecked Exception (optional comparison)
// Extending 'RuntimeException' makes it UNCHECKED:
// usually used for programming mistakes or invalid arguments.
class InvalidQuantityException extends RuntimeException {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

class TradingAccount {
    private double balance;

    public TradingAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // 'throws InsufficientFundsException' warns callers that this method might fail this way
    public void buyStock(String ticker, int quantity, double pricePerShare)
            throws InsufficientFundsException {

        // Guard against bad input using our unchecked custom exception
        if (quantity <= 0) {
            throw new InvalidQuantityException("Quantity must be at least 1. Got: " + quantity);
        }

        double totalCost = quantity * pricePerShare;

        // Enforce business rule using our checked custom exception
        if (totalCost > balance) {
            double shortfall = totalCost - balance;
            throw new InsufficientFundsException(
                "Not enough funds to buy " + quantity + " shares of " + ticker,
                shortfall
            );
        }

        balance -= totalCost;
        System.out.printf("SUCCESS: Bought %dx %s for ₹%.2f | Remaining balance: ₹%.2f%n",
                quantity, ticker, totalCost, balance);
    }
}

public class ExceptionDemo {
    public static void main(String[] args) {
        TradingAccount account = new TradingAccount(10_000.00);

        // Case 1: Normal trade (succeeds)
        executeTrade(account, "INFY", 5, 1_500.00);

        // Case 2: Triggers our custom CHECKED exception (InsufficientFundsException)
        executeTrade(account, "TCS", 2, 4_000.00);

        // Case 3: Triggers our custom UNCHECKED exception (InvalidQuantityException)
        executeTrade(account, "HDFCBANK", 0, 1_700.00);
    }

    // Helper method showing try-catch-finally in action
    private static void executeTrade(TradingAccount account, String ticker, int qty, double price) {
        System.out.println("\n--- Attempting trade: " + qty + "x " + ticker + " ---");
        try {
            account.buyStock(ticker, qty, price);
        } catch (InsufficientFundsException e) {
            // We can call custom methods like getShortfall() on our own exception class
            System.out.printf("ORDER REJECTED: %s (Short by ₹%.2f)%n", e.getMessage(), e.getShortfall());
        } catch (InvalidQuantityException e) {
            System.out.println("INVALID INPUT: " + e.getMessage());
        } finally {
            // Runs EVERY time whether the trade succeeded or threw an exception
            // (ideal for cleanup, releasing locks, or logging audit entries)
            System.out.println("[Audit Log] Trade attempt finished for " + ticker);
        }
    }
}

