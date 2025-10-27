import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Prompt for Year, Month
        int year = SafeInput.getRangedInt(in, "Enter your birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);

        int day = 0;

        // Determine number of days in month
        switch (month) {
            // 31-day months
            case 1:  // January
            case 3:  // March
            case 5:  // May
            case 7:  // July
            case 8:  // August
            case 10: // October
            case 12: // December
                day = SafeInput.getRangedInt(in, "Enter your birth day", 1, 31);
                break;

            // 30-day months
            case 4:  // April
            case 6:  // June
            case 9:  // September
            case 11: // November
                day = SafeInput.getRangedInt(in, "Enter your birth day", 1, 30);
                break;

            // February
            case 2:
                day = SafeInput.getRangedInt(in, "Enter your birth day", 1, 29);
                break;
        }

        int hour = SafeInput.getRangedInt(in, "Enter your birth hour (24-hour clock)", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter your birth minute", 1, 59);

        // Display results
        System.out.println("\nYou were born on " + month + "/" + day + "/" + year +
                " at " + hour + ":" + (minute < 10 ? "0" + minute : minute));
    }
}

