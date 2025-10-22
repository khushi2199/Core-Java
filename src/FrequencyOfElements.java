import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfElements {

    public static void main(String[] args)
    {
        List<String> items= List.of("apple", "avocado", "apple", "banana", "banana", "pears");
        Map<String, Long> freq= items.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(freq);
    }
}
