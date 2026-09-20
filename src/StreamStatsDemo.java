import java.util.Arrays;
import java.util.List;
import java.util.IntSummaryStatistics;

public class StreamStatsDemo {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

        int sum = list.stream().mapToInt(n -> n).sum();
        double avg = list.stream().mapToInt(n -> n).average().orElse(0);
        int min = list.stream().mapToInt(n -> n).min().orElse(0);
        int max = list.stream().mapToInt(n -> n).max().orElse(0);

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }
}