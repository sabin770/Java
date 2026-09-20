class Singleton {
    private static Singleton instance;

    private Singleton() {
        System.out.println("Singleton object created");
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    void show() {
        System.out.println("Singleton method called");
    }
}

public class SingletonDemo {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        s1.show();

        System.out.println("Same object: " + (s1 == s2));
    }
}