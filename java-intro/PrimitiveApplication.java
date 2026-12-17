public class PrimitiveApplication {
    public static void main(String[] args) {
        // Types primitifs

        // Entiers (signés => bit de signe)
        int a = 5;      // 4 octets
        long b = 5;     // 8 octets
        short c = 5;    // 2 octets
        byte d = 5;     // 1 octet

        // Caractères
        char e = 'a';   // 2 octets
        char f = 53;

        // Vrai / Faux
        boolean g = true; // 1 octet

        // Virgules flotantes
        float h = 5;    // 4 octets
        double i = 5;   // 8 octets

        // Entiers classe
        Integer z = null;


        // Les bases
        int j = 0b101; // Binaire, Base 2
        int k = 0xff; // Hexadécimal, base 16
        int l = 013; // Octal, base 8

        System.out.println(Integer.toBinaryString(j));

        // Les troncatures
        int m = 1000;
        byte n = (byte)m;

        System.out.println(Integer.toBinaryString(m));
        System.out.println(Integer.toBinaryString(n));
    }
}
