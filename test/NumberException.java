package test;

public class NumberException {
    
    public static void main(String[] args) {
        int a = 9;

        try {
           
            if (a < 10) {
                throw new InvalidNumberException("Error: 'a' is less then 10!");
            }
           
            
        } catch (InvalidNumberException e) {
           
            System.err.println("Caught custom exception " + e.getMessage());
        }
    }

    
}

