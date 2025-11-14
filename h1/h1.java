
public class h1 {
    public static void main(String[] args) {
        int zone = 3;        // beliebiger Testwert
        double price;

        switch (zone) {
            case 1:
                price = 2.00;
                break;
            case 2:
                price = 2.35;
                break;
            case 3:
            case 4:
                price = 2.85;
                break;
            case 5:
                price = 3.55;
                break;
            default:
                // ab 6 pauschal 4.00 €, zone ist laut Aufgabe immer positiv
                price = 4.00;
        }

        System.out.println("Zone:  " + zone);
        System.out.println("Preis: " + price + " €");
    }
}
