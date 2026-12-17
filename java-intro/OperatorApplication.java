public class OperatorApplication {
    public static void main(String[] args) {
        // Addition, soustraction, division, multiplication
        // Modulo, AND, OR, XOR
        // Inversion, Décalage de bits vers la droite (1), Décalade de bits vers la droite (2)
        // Décalage de bits vers la gauche
        // + - / * % & | ^ ~ >> >>> <<

        // andOr();
        // andOrXor();
        decalage();
    }

    static void decalage() {
        byte a = 5; // 101

        // Décalage vers la gauche
        // <<
        // On introduit des 0 à droite, autant de 0 que le décalage
        System.out.println(Integer.toBinaryString(a << 2));

        // Décalage vers la droite
        // >>
        // Introduit des 0 à gauche, autant de 0 que le décalage
        System.out.println(Integer.toBinaryString(a >> 2));

        // Décalage vers la droite en gardant le bit de signe
        // >>>
        // Introduit des 0 ou des 1 (selon le bit de signe) à gauche, autant de 0 ou de 1 que le décalage
        System.out.println(Integer.toBinaryString(a >>> 2));
    }

    static void andOrXor() {
        int a = 5;  // 101
        int b = 3;  // 011

        // AND &
        // Il faut avoir 1 partout pour avoir 1, sinon c'est 0
        System.out.println(a & b);
        System.out.println(Integer.toBinaryString(a & b));

        // OR |
        // 0 et 0 donne 0, sinon c'est 1
        System.out.println(a | b);
        System.out.println(Integer.toBinaryString(a | b));

        // XOR ^
        // 1 et 0 donne 1, 0 et 0 donne 0, 1 et 1 donne 0
        System.out.println(a ^ b);
        System.out.println(Integer.toBinaryString(a ^ b));

        // NOT ~ (Inversion)
        // On inverse les bits
        System.out.println(~a);
        System.out.println(Integer.toBinaryString(~a));

        // Inversion de signe -
        System.out.println(-a);
        System.out.println(Integer.toBinaryString(-a));
    }

    static void andOr() {
        // System.out.println(alwaysTrue() || alwaysFalse());
        // System.out.println(alwaysTrue() | alwaysFalse());

        // System.out.println(alwaysFalse() && alwaysTrue());
        System.out.println(alwaysFalse() & alwaysTrue());
    }

    static boolean alwaysTrue() {
        System.out.println("TRUE");
        return true;
    }

    static boolean alwaysFalse() {
        System.out.println("FALSE");
        return false;
    }
}
