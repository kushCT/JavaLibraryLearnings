import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Integer> myList = List.of(1,2,3,4,5);
        Stream<Integer> listStream = myList.stream();

        int[] arr = new int[]{1,2,3,4,5};
        IntStream intStream = Arrays.stream(arr);

        Stream<String> s = Stream.of("a","b","c");

        Stream<Integer> infstream = Stream.iterate(0, n->n+2);
        Stream<Double> doubleStream = Stream.generate(Math::random);



    }
}