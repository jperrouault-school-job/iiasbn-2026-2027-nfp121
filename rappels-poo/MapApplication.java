import java.util.HashMap;
import java.util.Map;

public class MapApplication {
    public static void main(String[] args) {
        Map<String, String> strings = new HashMap<>();

        strings.put("A","A");
        strings.put("B","B");
        strings.put("A","Z");

        System.out.println(strings.size());

        strings.forEach((key, value) -> System.out.println(key + " => " + value));
    }
}
