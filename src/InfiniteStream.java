import java.util.stream.Stream;

public class InfiniteStream {
    public static void main(String[] args)
    {
        Stream<Integer> infinite= Stream.iterate(0, n->n+1);
        infinite.limit(20).forEach(System.out::println);
    }
}
