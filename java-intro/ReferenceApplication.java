public class ReferenceApplication {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.a = 5;

        demo(d);
        System.out.println(d.a);
    }

    static void demo(Demo d) {
        d = new Demo();
        d.a = 6;
    }

    static class Demo {
        int a = 0;
    }
}
