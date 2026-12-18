public class PooApplication {
    public static void main(String[] args) {
        // Vehicule v1 = new Vehicule(); // PAS POSSIBLE CAR VEHICULE ABSTRACT
        // v1.demarrer();

        // Object v2 = new Vehicule(); // PAS POSSIBLE CAR VEHICULE ABSTRACT
        // v2.demarrer(); // PAS POSSIBLE
        // ((Vehicule)v2).demarrer();

        // Vehicule v3 = (Vehicule)v2;
        // v3.demarrer();

        // // COMPILATION OK MAIS EXECUTION KO
        // Object v4 = "VEHICULE";
        // ((Vehicule)v4).demarrer();

        System.out.println("----------");

        Vehicule voit1 = new Voiture();
        voit1.demarrer();

        Vehicule moto1 = new Moto();
        moto1.demarrer();
    }
}
