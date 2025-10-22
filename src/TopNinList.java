import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TopNinList {

    public static void main(String[] args)
    {
        List<Integer> number= List.of(5,200,100,1000,56,267);
        int n=3;
        List<Integer> topN=number.stream()
                .sorted(Comparator.reverseOrder())
                .limit(n)
                .collect(Collectors.toList());
        System.out.println(topN);
    }
}
