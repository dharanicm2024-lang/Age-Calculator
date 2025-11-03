import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== AGE CALCULATOR ===");
        System.out.print("Enter your Birth Year (YYYY): ");
        int year = scanner.nextInt();

        System.out.print("Enter your Birth Month (MM): ");
        int month = scanner.nextInt();

        System.out.print("Enter your Birth Day (DD): ");
        int day = scanner.nextInt();

        LocalDate today = LocalDate.now();
        LocalDate birthDate = LocalDate.of(year, month, day);

        if (birthDate.isAfter(today)) {
            System.out.println("❌ Birth date cannot be in the future!");
        } else {
            Period age = Period.between(birthDate, today);
            System.out.println("\n🎉 You are " + age.getYears() + " years, " 
                    + age.getMonths() + " months, and " 
                    + age.getDays() + " days old!");
        }

        scanner.close();
    }
}
