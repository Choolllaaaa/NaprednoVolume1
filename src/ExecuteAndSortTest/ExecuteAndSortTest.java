package ExecuteAndSortTest;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class ExecuteAndSort <E> {
    public static <E extends Comparable> List<E> execute(List<E> elements, Function<E, E> function) {
        return (List<E>) elements
                .stream()
                .map(function::apply)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }
}

public class ExecuteAndSortTest {
    public static void main(String[] args) {

    }
}
