import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {

    public static void main(String[] args)
    {
        String input= "swiss";
        Character firstNonRepeat= input.chars()
                .mapToObj(c-> (char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream()
                .filter(entry-> entry.getValue()==1)
                .map(entry-> entry.getKey())
                .findFirst()
                .orElse('_');

        System.out.println(firstNonRepeat);
    }
}
