import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByFirstCharacter {
    public static void main(String[] args)
    {
        List<String> list= Arrays.asList("Alice", "Aparna", "Rachel", "Bob", "Joey", "Rani");
        Map<Character, List<String>> firstCharGroup= list.stream().collect(Collectors.groupingBy(n->n.charAt(0)));
        System.out.println(firstCharGroup);
    }
}
