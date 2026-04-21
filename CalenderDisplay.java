import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Scanner;

public class CalenderDisplay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Input month and year
            System.out.print("Enter month (1-12): ");
            int month = scanner.nextInt();

            System.out.print("Enter year (e.g., 2026): ");
            int year = scanner.nextInt();

            // Validate month and year
            if (month < 1 || month > 12) {
                System.out.println("Invalid month. Please enter a value between 1 and 12.");
                return;
            }
            if (year < 1) {
                System.out.println("Invalid year. Please enter a positive value.");
                return;
            }

            // Display the calendar
            printCalendar(month, year);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numeric values.");
        } finally {
            scanner.close();
        }
    }

    // Method to print the calendar for a given month/year
    public static void printCalendar(int month, int year) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate firstDay = yearMonth.atDay(1);
        DayOfWeek firstDayOfWeek = firstDay.getDayOfWeek();
        int daysInMonth = yearMonth.lengthOfMonth();

        System.out.println("\n   " + yearMonth.getMonth() + " " + year);
        System.out.println("Su Mo Tu We Th Fr Sa");

        // Padding for the first week
        int value = firstDayOfWeek.getValue() % 7; // Sunday = 0
        for (int i = 0; i < value; i++) {
            System.out.print("   ");
        }

        // Print days of the month
        for (int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%2d ", day);
            if ((day + value) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}
