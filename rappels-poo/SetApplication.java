import java.util.HashSet;
import java.util.Set;

public class SetApplication {
    public static void main(String[] args) {
        Set<String> prenoms = new HashSet<>();

        prenoms.add("Jeremy");
        prenoms.add("Lucile");
        prenoms.add("Jeremy");

        System.out.println(prenoms.size());

        prenoms.forEach(System.out::println);
    }
}
