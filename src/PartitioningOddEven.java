import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitioningOddEven {
    public static void main(String[] args)
    {
        List<Integer> list= List.of(3,7,8,34,43,200,63);
        Map<Boolean, List<Integer>> partition= list.stream()
                .collect(Collectors.partitioningBy(n-> n%2==0));

        System.out.println(partition);
    }
}
