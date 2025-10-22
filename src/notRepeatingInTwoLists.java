import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class notRepeatingInTwoLists {
    public static void main(String[] args)
    {
        List<Integer> list1= Arrays.asList(2,23,26,40,100,200);
        List<Integer> list2= Arrays.asList(1,45,23,100,200);

        List<Integer> com1= list1.stream()
                .filter(n->!list2.contains(n))
                .collect(Collectors.toList());
        List<Integer> com2= list2.stream()
                .filter(n->!list1.contains(n))
                .collect(Collectors.toList());

        List<List<Integer>> notCom= Arrays.asList(com1, com2);
        notCom.stream().flatMap(List::stream).forEach(System.out::println);

    }
}
