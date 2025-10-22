import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapDemo {
    public static void main(String[] args)
    {
       List<List<Integer>> flatMap= Arrays.asList(Arrays.asList(1,2,3), Arrays.asList(4,5,6));
        flatMap.stream().flatMap(List::stream).forEach(System.out::println);


        //squaring of numbers and collecting in a list

       /* List<Integer> numbers = Arrays.asList(1, 2, 3);
        List<Integer> squared = numbers.stream().map(n-> n * n).collect(Collectors.toList());
        System.out.println(squared); */
    }
}
