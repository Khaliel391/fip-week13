import java.time.LocalDate;
import java.util.Scanner;
import java.time.DayOfWeek;

public class task3{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter year");
        int year = scanner.nextInt();
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("select a month by number \n 1: January \n 2: February \n 3: March \n 4: April \n 5: May \n 6: June \n 7: July \n 8: August \n 9: September \n 10: October \n 11: November \n 12: December");
        int month = scanner.nextInt();
        Scanner scanner2 = new Scanner(System.in);
        System.out.println("enter day");
        int day = scanner.nextInt();

        LocalDate date = LocalDate.of(year, month, day);

        if (date.getDayOfWeek() == DayOfWeek.FRIDAY && day == 13) {
            System.out.println(date + " is Friday the " + 13);
        } else {
            System.out.println(date + " is NOT Friday the "+ 13);
        }
        scanner.close();
        scanner1.close();
        scanner2.close();
    }
}
 
    

