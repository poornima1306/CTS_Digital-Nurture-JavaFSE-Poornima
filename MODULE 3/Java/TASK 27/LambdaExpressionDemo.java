import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaExpressionDemo {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Hari");
        names.add("Priya");
        names.add("Arun");
        names.add("Divya");
        names.add("Kumar");

        // Sort using Lambda Expression
        Collections.sort(names, (a, b) -> a.compareTo(b));

        System.out.println("Sorted List:");

        for (String name : names) {
            System.out.println(name);
        }
    }
}