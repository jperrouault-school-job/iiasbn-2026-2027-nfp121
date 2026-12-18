public class DbContext {
    // private final static DbContext instance = new DbContext();
    private static DbContext instance;

    private DbContext() { }

    public static DbContext getInstance() {
        if (instance == null) {
            instance = new DbContext();
        }

        return instance;
    }
}
