import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatingChar {

    public static void main(String[] args)
    {
        String input="Mississippi";

        Set<Map.Entry<Character, Long>> RepeatChar= input.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream()
                .filter(entry->entry.getValue()>1)
             //   .map(entry-> entry.getKey())
                .collect(Collectors.toSet());

        System.out.println("The repeating characters are " + RepeatChar);
    }
}
