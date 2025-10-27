import java.util.Scanner;

public class Reggie {

    /**
     * Prompts user for a string that matches the given regex pattern.
     *
     * @param pipe   Scanner for input
     * @param prompt message to display
     * @param regEx  regex pattern
     * @return valid string matching the regex
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String response;
        do {
            System.out.print(prompt + ": ");
            response = pipe.nextLine();
            if (!response.matches(regEx)) {
                System.out.println("Input does not match the required pattern. Try again.");
            }
        } while (!response.matches(regEx));
        return response;
    }
}
