public class IFaceFonctionnelleApplication {
    public static void main(String[] args) {
        IFace iface = new IFace() {
            @Override
            public void methodeA(String arg1) {
                System.out.println("Coucou");
            }
        };

        iface.methodeA("");


        IFace iface2 = (arg1) -> {
            System.out.println("La chose à faire");
        };

        iface2.methodeA("");

        IFace iface3 = IFaceFonctionnelleApplication::methodeAdemo;

        iface3.methodeA("");

        IFaceMath addition = (a, b) -> {
            return a + b;
        };

        IFaceMath soustraction = (a, b) -> a - b;

        System.out.println(addition.operation(5, 8));
        System.out.println(soustraction.operation(5, 4));
    }

    static void methodeAdemo(String arg1) {
        System.out.println("La méthode A démo");
    }
}
