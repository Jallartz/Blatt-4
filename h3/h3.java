public class h3 {
    public static void main(String[] args) {
        float celsiusFloat = 14.2f;    // beliebiger Wert
        float fahrenheitFloat;

        double celsiusDouble = 14.2;   // beliebiger Wert
        double fahrenheitDouble;

        // Berechnung ausschließlich mit float-Variablen
        fahrenheitFloat = celsiusFloat * 9f / 5f + 32f;

        // Berechnung ausschließlich mit double-Variablen
        fahrenheitDouble = celsiusDouble * 9.0 / 5.0 + 32.0;

        System.out.println("FLOAT-Berechnung:");
        System.out.println("Celsius (float):     " + celsiusFloat);
        System.out.println("Fahrenheit (float):  " + fahrenheitFloat);

        System.out.println();

        System.out.println("DOUBLE-Berechnung:");
        System.out.println("Celsius (double):    " + celsiusDouble);
        System.out.println("Fahrenheit (double): " + fahrenheitDouble);
    }
}
