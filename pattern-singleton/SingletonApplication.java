public class SingletonApplication {
    public static void main(String[] args) {
        // DbContext db1 = new DbContext();
        // DbContext db2 = new DbContext();

        DbContext db1 = DbContext.getInstance();
        DbContext db2 = DbContext.getInstance();

        // renvoie true
        System.out.println(db1 == db2);
    }
}
