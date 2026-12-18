import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;

public class ListApplication {
    public static void main(String[] args) {
        // List<String> prenoms = new ArrayList<>();
        List<String> prenoms = new LinkedList<>();

        prenoms.add("Jeremy");
        prenoms.add("Lucile");
        prenoms.add("Jeremy");

        System.out.println(prenoms.size());

        for (String p : prenoms) {
            System.out.println(p);
        }

        prenoms.forEach(p -> System.out.println(p));
        prenoms.forEach(System.out::println);

        forEach(prenoms);
    }

    static void forEach(List<String> list) {
        for (String t : list) {
            System.out.println(t);
        }
    }
}
