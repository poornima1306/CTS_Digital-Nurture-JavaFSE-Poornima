public class PatternMatchingSwitchDemo {

    public static void identifyType(Object obj) {

        switch (obj) {
            case Integer i ->
                System.out.println("Integer Value: " + i);

            case String s ->
                System.out.println("String Value: " + s);

            case Double d ->
                System.out.println("Double Value: " + d);

            case Long l ->
                System.out.println("Long Value: " + l);

            case null ->
                System.out.println("Object is null");

            default ->
                System.out.println("Unknown Type");
        }
    }

    public static void main(String[] args) {

        identifyType(100);
        identifyType("Hello Java");
        identifyType(99.99);
        identifyType(123456789L);
        identifyType(null);
        identifyType(true);
    }
}