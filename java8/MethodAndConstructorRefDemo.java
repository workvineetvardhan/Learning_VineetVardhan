package java8;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static void printUpper(String text) {
        System.out.println(text.toUpperCase());
    }
}

public class MethodAndConstructorRefDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("alice", "bob", "charlie");

        // 1. Static method reference: cleaner than s -> User.printUpper(s)
        System.out.println("--- Static Method Ref ---");
        names.forEach(User::printUpper);

        // 2. Instance method reference on a specific object (System.out)
        System.out.println("--- Instance Method Ref ---");
        names.forEach(System.out::println);

        // 3. Constructor reference: maps a String directly to a new User object
        Function<String, User> userCreator = User::new;
        User u = userCreator.apply("Diana");
        System.out.println("Created user: " + u.getName());
    }
}

