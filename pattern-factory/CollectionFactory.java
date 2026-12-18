import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class CollectionFactory {
    private CollectionFactory() { }

    public static <T> Collection<T> createCollection(boolean allowDuplicate, boolean arrayBased) {
        if (allowDuplicate) {
            return arrayBased ? new ArrayList<>() : new LinkedList<>();
        }

        return arrayBased ? new HashSet<>() : new LinkedHashSet<>();
    }
}
