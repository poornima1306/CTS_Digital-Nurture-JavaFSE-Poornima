import java.util.List;
import java.util.stream.Collectors;

// Record Definition
record Person(String name, int age) {}

public class RecordDemo {
    public static void main(String[] args) {

        // Create Record Instances
        Person p1 = new Person("Hari", 21);
        Person p2 = new Person("Priya", 17);
        Person p3 = new Person("Arun", 25);

        // Print Records
        System.out.println("Person Details:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // Store in List
        List<Person> people = List.of(p1, p2, p3);

        // Filter people with age >= 18
        List<Person> adults = people.stream()
                                    .filter(person -> person.age() >= 18)
                                    .collect(Collectors.toList());

        System.out.println("\nAdults (Age >= 18):");

        adults.forEach(System.out::println);
    }
}