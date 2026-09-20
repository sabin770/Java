import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String message);
}

class Subscriber implements Observer {
    String name;

    Subscriber(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

class Channel {
    List<Observer> subscribers = new ArrayList<>();

    void subscribe(Observer o) {
        subscribers.add(o);
    }

    void notifyAll(String message) {
        for (Observer o : subscribers) {
            o.update(message);
        }
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        Channel channel = new Channel();

        channel.subscribe(new Subscriber("Sabin"));
        channel.subscribe(new Subscriber("Savin"));

        channel.notifyAll("New video uploaded");
    }
}