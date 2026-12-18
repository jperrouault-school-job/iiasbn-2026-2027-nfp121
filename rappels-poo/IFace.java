@FunctionalInterface // Optionel
public interface IFace {
    public void methodeA(String arg1);
    // public void methodeC(String arg1); // INTERDIT SI INTERFACE FONCTIONNELLE

    public default void methodeB() {
        System.out.println("Un comportement par défaut");
    }
}
