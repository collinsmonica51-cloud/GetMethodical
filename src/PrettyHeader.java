public class PrettyHeader {

    /**
     * Prints a pretty header 60 characters wide with message centered.
     *
     * @param msg the message to display
     */
    public static void prettyHeader(String msg) {
        final int WIDTH = 60;
        final int STAR_COUNT = 3; // stars at each end

        // Top border
        for (int i = 0; i < WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Mi
    }
}
