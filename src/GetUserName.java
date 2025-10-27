import java.util.Scanner;

public class GetUserName {

    /**
     * Prompts the user for a non-zero length string.
     *
     * @param pipe   a Scanner instance for input
     * @param prompt the message shown to the user
     * @return a non-empty string
     */
    public static String getZeroLengthString(Scanner pipe, String prompt) {
        String retString = "";

        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.trim().isEmpty());

        return retString;
    }
}

