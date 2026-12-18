import java.util.Iterator;
import java.util.List;

// Pour voir le Bytecode généré
// javac IteratorApplication.java
// javap -c IteratorApplication

public class IteratorApplication {
    public static void main(String[] args) {
        List<String> strings = List.of("A", "B", "C", "D");

        Iterator<String> it = strings.iterator();

        while (it.hasNext()) {
            String val = it.next();

            System.out.println(val);
        }

        // VRAIMENT EQUIVALENT

        for (String val : strings) {
            System.out.println(val);
        }
    }
}
