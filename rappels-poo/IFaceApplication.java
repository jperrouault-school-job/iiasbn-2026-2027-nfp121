public class IFaceApplication {
    public static void main(String[] args) {
        IFace iface = new IFaceImpl();

        IFace iface2 = new IFace() {
            @Override
            public void methodeA(String arg1) {
                System.out.println("Coucou");
            }
        };

        iface2.methodeA("");
    }
}
