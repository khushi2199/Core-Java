import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateInList {
    public static void main(String[]args)
    {
        List<Integer> list= Arrays.asList(1,4,6,4,6,1,3,8,9,23,14,54,54,67,3);
        Set<Integer> set= new LinkedHashSet<>();
        List<Integer> dupe= list.stream().filter(x->!set.add(x)).collect(Collectors.toList());
        System.out.println(dupe);

    }
}
