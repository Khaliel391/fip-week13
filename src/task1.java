import java.time.YearMonth;
import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter year to check months");
        int year = scanner.nextInt();
        for (int month = 1; month <= 12; month++) {
            YearMonth ym = YearMonth.of(year, month);
            int daysInMonth = ym.lengthOfMonth();
            System.out.println(ym.getMonth() + " has " + daysInMonth + " days.");
        }
        scanner.close();
    }
}
