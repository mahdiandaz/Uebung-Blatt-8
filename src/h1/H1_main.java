package h1;

public class H1_main {
    public static void main(String[] args) {

        Bruch b1 = new Bruch(2, 5);
        Bruch b2 = new Bruch(8, 12);
        Bruch b3 = new Bruch(5, 3);
        Bruch b4 = new Bruch(15, 9);

        b1.shorten();
        b2.shorten();
        b3.shorten();
        b4.shorten();

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);
        System.out.println(b4);

        System.out.println(b3.hasSameValueAs(b4));
    }
}
