
public class p1 {
    public static void main(String[] args) {

        int stockwerk = 3;   // beliebiger Testwert für Teil 1

        // -------------------------
        // Teil 1
        // -------------------------
        System.out.println("=== Teil 1 ===");

        switch (stockwerk) {
            case 0:
                System.out.println("Angebote");
                break;
            case 1:
                System.out.println("Damenbekleidung");
                break;
            case 2:
                System.out.println("Herrenbekleidung");
                break;
            case 3:
                System.out.println("Kinderbekleidung");
                break;
            case -1:
                System.out.println("Parkhaus");
                break;
            default:
                System.out.println("unbekannt");
        }
    }
}
        // ---------------------
