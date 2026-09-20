import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamFilterMapSorted {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(50);
        list.add(15);
        list.add(30);
        list.add(45);
        list.add(20);
        list.add(10);

        System.out.println("Original: " + list);

        List<Integer> result = list.stream()
                .filter(n -> n > 15)
                .map(n -> n * 2)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Filtered (>15), Mapped (x2), Sorted: " + result);
    }
}