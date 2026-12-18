public class StaticApplication {
    public static void main(String[] args) {
        DemoStatic ds1 = new DemoStatic();
        ds1.compteur = 2;

        DemoStatic ds2 = new DemoStatic();
        ds2.compteur = 3;

        System.out.println(ds1.compteur);
        System.out.println(ds2.compteur);
    }
}
