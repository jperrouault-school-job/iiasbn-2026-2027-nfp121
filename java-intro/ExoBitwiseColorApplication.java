public class ExoBitwiseColorApplication {
    public static void main(String[] args) {
        int couleur = 0xA2B904;

        // La couleur est codée sur 3 blocs (R, G, B) de 8 bits
        // On veut décaler de 2, puis de 1, puis de 0

        int red = 0xFF & couleur >> (2 * 8);
        int green = 255 & couleur >> (1 * 8);
        int blue = 0xFF & couleur;

        System.out.println("Rouge => " + red);
        System.out.println("Green => " + green);
        System.out.println("Blue => " + blue);
    }
}
