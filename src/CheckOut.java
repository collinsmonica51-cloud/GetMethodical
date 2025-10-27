import java.util.Scanner;

public class CheckOut {

    // --- existing methods (getInt, getDouble, getRangedInt, etc.) ---

    /**
     * Gets a double value within a specified inclusive range.
     *
     * @param pipe   Scanner instance
     * @param prompt Prompt message
     * @param low    Minimum acceptable double
     * @param high   Maximum acceptable double
     * @return a valid double within the range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retVal = 0;
        boolean valid = false;

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                if (retVal >= low && retVal <= high) {
                    valid = true;
                } else {
                    System.out.println("Input is out of range. Please try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
            }
            pipe.nextLine(); // clear buffer
        } while (!valid);

        return retVal;
    }

    /**
     * Prompts the user for a Yes or No confirmation.
     *
     * @param pipe   Scanner instance
     * @param prompt Prompt message
     * @return true for yes, false for no
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean valid = false;
        boolean retVal = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().trim().toUpperCase();
            if (response.equals("Y")) {
                retVal = true;
                valid = true;
            } else if (response.equals("N")) {
                retVal = false;
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!valid);

        return retVal;
    }
}

