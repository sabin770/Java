import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Savin");
        Optional<String> empty = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);

        System.out.println("isPresent: " + name.isPresent());
        System.out.println("get: " + name.get());
        System.out.println("orElse: " + empty.orElse("Default"));
        System.out.println("empty.isPresent: " + empty.isPresent());
        System.out.println("nullable.isPresent: " + nullable.isPresent());

        name.ifPresent(n -> System.out.println("Value: " + n));
    }
}