import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamCollectDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        List<Integer> doubled = list.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());
        System.out.println("Doubled: " + doubled);

        String joined = list.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);
    }
}