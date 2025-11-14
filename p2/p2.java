
public class p2 {
    public static void main(String[] args) {

        int a = 3, b = 5, c = 6;
        int intResult;
        double x = 1.5, y = 2.3;
        double doubleResult;

        System.out.println("=== Ausdrucksberechnungen ===");

        // (a)
        intResult = c - a * 3;
        System.out.println("(a)  c - a * 3 = " + intResult);

        // (b)
        intResult = c / b; // int Division → 1
        System.out.println("(b)  c / b = " + intResult);

        // (c)
        intResult = a + b / c; // 5/6 = 0 → a+0 = 3
        System.out.println("(c)  a + b / c = " + intResult);

        // (d)
        doubleResult = (double) c / b;  // mathematisch korrekt (6/5 = 1.2)
        System.out.println("(d)  c / b = " + doubleResult);

        // (e)
        doubleResult = c + (double) a / b; // mathematisch 6.6
        System.out.println("(e)  c + a / b = " + doubleResult);

        // (f)
        doubleResult = x + y * b; // mathematisch korrekt
        System.out.println("(f)  x + y * b = " + doubleResult);
    }
}
