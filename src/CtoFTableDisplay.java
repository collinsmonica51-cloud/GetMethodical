public class CtoFTableDisplay {
    public static void main(String[] args) {
        // Print table header
        System.out.printf("%-10s %10s\n", "Celsius", "Fahrenheit");
        System.out.println("--------------------------");

        // Loop from -100 to 100 Celsius
        for (int c = -100; c <= 100; c++) {
            double f = CtoF(c); // call the conversion method
            System.out.printf("%-10d %10.2f\n", c, f);
        }
    }

    /**
     * Converts Celsius to Fahrenheit
     *
     * @param Celsius temperature in Celsius
     * @return equivalent Fahrenheit temperature
     */
    public static double CtoF(double Celsius) {
        return (Celsius * 9.0 / 5.0) + 32.0;
    }
}

