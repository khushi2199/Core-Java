import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class evenComesFirst {
    public static void main(String[] args)
    {
        List<Integer> list= Arrays.asList(100,45,34,23,26,200,55,47,1000);

        List<Integer> even= list.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());

        List<Integer> odd= list.stream()
                .filter(n->n%2!=0)
                .collect(Collectors.toList());

        List<List<Integer>> join= Arrays.asList(even,odd);
        join.stream().flatMap(List::stream).forEach(System.out::println);
    }
}
