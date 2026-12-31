package java8;


    import java.util.function.Predicate;

// @FunctionalInterface isn't strictly required, but it stops anyone from
// accidentally adding a second abstract method and breaking our lambdas.
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

public class FunctionalAndLambdaDemo {
    public static void main(String[] args) {
        // Before Java 8, we'd need a clunky anonymous inner class here.
        // Now we just pass the behavior directly.
        MathOperation add = (a, b) -> a + b;
        MathOperation multiply = (a, b) -> a * b;

        System.out.println("Add: " + add.operate(10, 5));
        System.out.println("Multiply: " + multiply.operate(10, 5));

        // Using Java's built-in Predicate functional interface
        Predicate<String> isLongWord = word -> word.length() > 5;
        System.out.println("Is 'Developer' a long word? " + isLongWord.test("Developer"));

        // Quick way to spin up a thread without boilerplate
        Runnable task = () -> System.out.println("Running on thread: " + Thread.currentThread().getName());
        new Thread(task).start();
    }
}
