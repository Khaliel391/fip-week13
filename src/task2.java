import java.time.LocalDate;
import java.util.Scanner;
import java.time.DayOfWeek;

public class task2 {
    public static void main(String[] args) {
        int year = LocalDate.now().getYear(); 
        Scanner scanner = new Scanner(System.in);
        System.out.println("select a month by number \n 1: January \n 2: February \n 3: March \n 4: April \n 5: May \n 6: June \n 7: July \n 8: August \n 9: September \n 10: October \n 11: November \n 12: December");
        int month = scanner.nextInt();  
        LocalDate date = LocalDate.of(year, month, 1);
        int lengthOfMonth = date.lengthOfMonth();

        System.out.println("Mondays in " + date.getMonth() + " " + year + ":");
        for (int day = 1; day <= lengthOfMonth; day++) {
            LocalDate d = LocalDate.of(year, month, day);
            if (d.getDayOfWeek() == DayOfWeek.MONDAY) {
                System.out.println(d);
            }
        scanner.close();    
        }
    }
}
