public class h2 {
    public static void main(String[] args) {
        int input = 10;  // beliebiger Testwert: 0, 1, 10 oder 11

        boolean x, y;
        boolean a, b, c;

        // x nur dann true, wenn input 10 oder 11 ist
        x = (input == 10 || input == 11);

        // y nur dann true, wenn input 11 oder 1 ist
        y = (input == 11 || input == 1);

        // E1: x ist wahr  →  x
        // E2: y ist wahr  →  y
        // E3: x und y sind unterschiedlich → x != y

        // a nur dann true, wenn E1 und E2 erfüllt sind
        a = x && y;

        // b nur dann true, wenn mindestens eine von E1 oder E3 erfüllt ist
        b = x || (x != y);

        // c nach der gegebenen Wahrheitstabelle
        // (ergibt sich zu: c = !y)
        c = !y;

        System.out.println("input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}
