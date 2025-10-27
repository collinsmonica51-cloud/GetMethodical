import java.util.Scanner;

public class FavNumbers {

    /**
     * Prompts the user for a non-zero length string.
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";

        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.trim().isEmpty());

        return retString;
    }

    /**
     * Prompts the user for an integer with no range constraints.
     */
    public static int getInt(Scanner pipe, String prompt) {
        int retVal = 0;
        boolean valid = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter an integer value.");
            }
            pipe.nextLine(); // clear buffer
        } while (!valid);

        return retVal;
    }

    /**
     * Prompts the user for a double with no range constraints.
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double retVal = 0;
        boolean valid = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a decimal number.");
            }
            pipe.nextLine(); // clear buffer
        } while (!valid);

        return retVal;
    }
}
