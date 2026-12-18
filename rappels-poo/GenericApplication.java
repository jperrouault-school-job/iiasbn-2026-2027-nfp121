import java.util.ArrayList;
import java.util.List;

public class GenericApplication {
    public static void main(String[] args) {
        DemoGeneric<String> dg = new DemoGeneric<>();
        DemoGeneric<Integer> dgint = new DemoGeneric<>();
        List<String> strings = new ArrayList<>();

        dg.demo("test");
        dgint.demo(4);

        strings.add("test");
    }
}
