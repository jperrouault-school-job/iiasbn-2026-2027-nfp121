import java.util.Collection;

public class FactoryApplication {
    public static void main(String[] args) {
        Collection<String> col1 = CollectionFactory.createCollection(true, true);
        Collection<Integer> col2 = CollectionFactory.createCollection(false, true);
    }
}
