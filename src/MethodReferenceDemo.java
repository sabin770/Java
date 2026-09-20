import java.util.function.Supplier;
import java.util.function.Function;

class Message {
    String text;

    Message() {
        text = "Hello from Constructor";
    }

    Message(String text) {
        this.text = text;
    }

    static void staticMethod() {
        System.out.println("Static method reference");
    }

    void instanceMethod() {
        System.out.println("Instance method reference");
    }
}

public class MethodReferenceDemo {
    public static void main(String[] args) {
        // Static method reference
        Runnable r = Message::staticMethod;
        r.run();

        // Instance method reference
        Message m = new Message();
        Runnable r2 = m::instanceMethod;
        r2.run();

        // Constructor method reference
        Supplier<Message> s = Message::new;
        Message m2 = s.get();
        System.out.println(m2.text);

        // Constructor with parameter
        Function<String, Message> f = Message::new;
        Message m3 = f.apply("Hello from Parameter");
        System.out.println(m3.text);
    }
}